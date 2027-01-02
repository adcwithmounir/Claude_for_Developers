import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Sentences {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static ObjectMapper json = ObjectMappers.jsonMapper();

    static void live(Consumer<String> screen) throws IOException {
        Path file = Path.of("pieces.json");
        if (Files.exists(file)) {
            List.of(json.readValue(file.toFile(), String[].class)).forEach(screen);
            return;
        }
        var params = MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(4000)
            .addUserMessage("Present a yoga class to a new member of a gym, in six "
                + "short sentences. Plain text, and a period after each sentence.")
            .build();
        List<String> pieces = new ArrayList<>();
        try (var stream = client.messages().createStreaming(params)) {
            for (var event : stream) {
                event.contentBlockDelta().flatMap(part -> part.delta().text())
                    .ifPresent(part -> {
                        screen.accept(part.text());
                        pieces.add(part.text());
                    });
            }
        }
        json.writeValue(file.toFile(), pieces);
    }

    static StringBuilder buffer = new StringBuilder();

    static void add(String piece) {
        buffer.append(piece);
        int end = buffer.indexOf(". ");
        while (end >= 0) {
            System.out.println("> " + buffer.substring(0, end + 1));
            buffer.delete(0, end + 2);
            end = buffer.indexOf(". ");
        }
    }

    public static void main(String[] args) throws IOException {
        // Step 1: show each piece when it arrives
        live(piece -> {
            System.out.print(piece + "|");
            System.out.flush();
        });
        System.out.println("\n");

        // Step 2: wait for a complete sentence
        live(Sentences::add);

        // Step 3: the rest, at the end
        System.out.println("> " + buffer);
    }
}
