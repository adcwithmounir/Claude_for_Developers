import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Events {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static ObjectMapper json = ObjectMappers.jsonMapper();

    static List<String> ask(String question) throws IOException {
        Path file = Path.of("events.jsonl");
        if (!Files.exists(file)) {
            var params = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .addUserMessage(question)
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

    public static void main(String[] args) throws IOException {
        // Step 1: the name of each event
        List<String> lines = ask("I'm a beginner. Yoga or boxing? "
            + "Answer in two short sentences.");
        for (String line : lines) {
            JsonNode event = json.readTree(line);
            System.out.println(event.get("type").asText()
                + " " + event.path("index").asText());
        }

        // Step 2: put the pieces together
        StringBuilder text = new StringBuilder();
        for (String line : lines) {
            JsonNode piece = json.readTree(line).path("delta").path("text");
            if (piece.isTextual()) {
                System.out.println("[" + piece.asText() + "]");
                text.append(piece.asText());
            }
        }
        System.out.println("text: " + text);

        // Step 3: the end of the message
        for (String line : lines) {
            JsonNode event = json.readTree(line);
            String type = event.get("type").asText();
            if (type.equals("message_delta")) {
                System.out.println("stop: " + event.at("/delta/stop_reason").asText());
                System.out.println("tokens: "
                    + event.at("/usage/output_tokens").asText());
            }
            if (type.equals("message_stop")) {
                System.out.println("The message is complete.");
            }
        }
    }
}
