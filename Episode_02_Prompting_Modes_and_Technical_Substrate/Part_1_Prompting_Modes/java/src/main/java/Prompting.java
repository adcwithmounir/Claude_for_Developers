import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Prompting {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String TASK = "Write a booking note for the team of the gym.\n";
    static final String SARA = """

        Message: Hi, it's Sara! Can I come to the yoga class on Tuesday at 6 pm?
        Note:""";
    static final String FIRST = """

        Message: Hello, Tom here. One place for boxing on Monday at 7 in the evening.
        Note: boxing > Mon > 19:00 > Tom
        """;
    static final String NADIA = """

        Message: This is Nadia. I want to do pilates on Friday, after work.
        Note:""";
    static final String OTHERS = """

        Message: Can Leo join the dance class on Saturday, some time in the morning?
        Note: dance > Sat > ASK > Leo

        Message: Emma again! I'd like to do the cycling class, at 10 am.
        Note: cycling > ASK > 10:00 > Emma
        """;

    static void ask(String name, String prompt) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            Message answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .addUserMessage(prompt)
                .build());
            long sent = answer.usage().inputTokens();
            StringBuilder text = new StringBuilder();
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, "--- %s, sent: %d tokens\n%s\n"
                .formatted(name, sent, text));
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: zero-shot, only the instruction
        ask("zero-shot", TASK + SARA);

        // Step 2: one-shot, one example
        ask("one-shot", TASK + FIRST + SARA);

        // Step 3: a message without the hour
        ask("one-shot-no-hour", TASK + FIRST + NADIA);

        // Step 4: multi-shot, three examples
        ask("multi-shot", TASK + FIRST + OTHERS + NADIA);
    }
}
