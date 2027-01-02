import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.helpers.MessageAccumulator;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Choose {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static MessageCreateParams request(String question, int limit) {
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(limit)
            .addUserMessage(question)
            .build();
    }

    static double seconds(long start) {
        return (System.currentTimeMillis() - start) / 1000.0;
    }

    static void compare(String name, String question) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            long start = System.currentTimeMillis();
            client.messages().create(request(question, 4000));
            double wait = seconds(start);

            start = System.currentTimeMillis();
            double first = 0;
            try (var stream = client.messages()
                    .createStreaming(request(question, 4000))) {
                for (var event : stream) {
                    var part = event.contentBlockDelta();
                    if (first == 0 && part.flatMap(p -> p.delta().text()).isPresent()) {
                        first = seconds(start);
                    }
                }
            }
            Files.writeString(file, String.format(
                "%s | wait: %.1f s | stream: first %.1f s, end %.1f s",
                name, wait, first, seconds(start)));
        }
        System.out.println(Files.readString(file));
    }

    static Message complete(MessageCreateParams params) {
        MessageAccumulator all = MessageAccumulator.create();
        try (var stream = client.messages().createStreaming(params)) {
            stream.stream().forEach(all::accumulate);
        }
        return all.message();
    }

    public static void main(String[] args) throws IOException {
        // Step 1: a short answer, for our program
        compare("short", "The shower is cold! Is it a complaint? Only YES or NO.");

        // Step 2: a long answer, for a person
        compare("long", "Write the rules of a gym, in about 400 words.");

        // Step 3: a very high limit
        var big = request("Write one sentence to welcome a new member.", 64000);
        Path file = Path.of("big.txt");
        if (!Files.exists(file)) {
            Message answer = complete(big);
            Files.writeString(file, "stop: " + answer.stopReason().get()
                + ", tokens: " + answer.usage().outputTokens());
        }
        System.out.println(Files.readString(file));
    }
}
