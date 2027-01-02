import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Debug {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static JsonNode read(String name) throws IOException {
        return ObjectMappers.jsonMapper().readTree(Files.readString(Path.of(name)));
    }

    static void check(String name) throws IOException {
        JsonNode trace = read(name);
        int problems = 0;
        if (trace.at("/tool/description").asText().length() < 60) {
            System.out.println("TOOL: the description is too short");
            problems++;
        }
        int memory = trace.at("/memory/memory_tokens").asInt();
        int request = trace.at("/memory/request_tokens").asInt();
        if (memory > request / 2) {
            System.out.println("MEMORY: " + memory + " tokens of " + request);
            problems++;
        }
        for (JsonNode turn : trace.get("turns")) {
            if (turn.get("stop_reason").isNull()) {
                System.out.println("STREAM: a message without an end is in the history");
                problems++;
            }
            if (!turn.get("sent_back").equals(turn.get("received"))) {
                System.out.println("CONTEXT: received " + turn.get("received")
                    + ", sent back " + turn.get("sent_back"));
                problems++;
            }
        }
        System.out.println(name + ": " + problems + " problems\n");
    }

    public static void main(String[] args) throws IOException {
        // Step 1: read the trace, turn by turn
        for (JsonNode turn : read("trace.json").get("turns")) {
            System.out.println("stop reason: " + turn.get("stop_reason").asText()
                + ", received " + turn.get("received"));
        }
        System.out.println();

        // Step 2: one check for each layer
        check("trace.json");
        check("fixed.json");

        // Step 3: a second opinion, from Claude
        Path file = Path.of("debug-claude.txt");
        if (!Files.exists(file)) {
            var answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .addUserMessage("This is the trace of an agent that uses the Claude API. "
                    + "It has four bugs. For each bug, write one line of plain text: "
                    + "the problem, then the fix. Short and simple words.\n"
                    + Files.readString(Path.of("trace.json")))
                .build());
            var text = new StringBuilder();
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, text);
        }
        System.out.println(Files.readString(file));
    }
}
