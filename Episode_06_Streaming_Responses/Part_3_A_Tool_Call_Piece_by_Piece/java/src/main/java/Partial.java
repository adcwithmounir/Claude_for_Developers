import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.ThinkingConfigDisabled;
import com.anthropic.models.messages.Tool;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Partial {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static ObjectMapper json = ObjectMappers.jsonMapper();
    static final Tool TOOL = Tool.builder()
        .name("book_class")
        .description("Book a class of the gym for a customer.")
        .inputSchema(Tool.InputSchema.builder()
            .properties(JsonValue.from(Map.of(
                "name", Map.of("type", "string"),
                "sport", Map.of("type", "string"),
                "places", Map.of("type", "integer"),
                "note", Map.of("type", "string"))))
            .required(List.of("name", "sport", "places", "note"))
            .build())
        .build();

    static List<String> ask(int limit) throws IOException {
        Path file = Path.of("limit-" + limit + ".jsonl");
        if (!Files.exists(file)) {
            var params = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(limit)
                .addTool(TOOL)
                .thinking(ThinkingConfigDisabled.builder().build())
                .addUserMessage("Book yoga for Sara, 12 places. "
                    + "Note: it's a birthday, and we bring our own mats.")
                .build();
            List<String> lines = new ArrayList<>();
            try (var stream = client.messages().createStreaming(params)) {
                for (var event : stream) {
                    lines.add(json.writeValueAsString(event));
                }
            }
            Files.write(file, lines);
        }
        return Files.readAllLines(file);
    }

    static boolean valid(String text) {
        try {
            json.readTree(text);
            return true;
        } catch (JsonProcessingException error) {
            return false;
        }
    }

    static void run(List<String> lines) throws IOException {
        StringBuilder input = new StringBuilder();
        String reason = "";
        for (String line : lines) {
            JsonNode delta = json.readTree(line).path("delta");
            input.append(delta.path("partial_json").asText());
            reason = delta.path("stop_reason").asText(reason);
        }
        System.out.println("stop: " + reason + ", valid: " + valid(input.toString()));
        if (reason.equals("tool_use") && valid(input.toString())) {
            System.out.println("BOOKED: " + input);
        } else {
            System.out.println("NOTHING BOOKED: " + input);
        }
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the pieces of the input
        StringBuilder input = new StringBuilder();
        for (String line : ask(4000)) {
            String piece = json.readTree(line).at("/delta/partial_json").asText();
            if (!piece.isEmpty()) {
                input.append(piece);
                System.out.println(valid(input.toString()) + " [" + piece + "]");
            }
        }

        // Step 2: the tool runs only at the end
        run(ask(4000));

        // Step 3: the limit cuts the call
        run(ask(80));
    }
}
