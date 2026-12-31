import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Examples {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String TASK = """
        Which team of the gym must answer this message?
        RECEPTION, COACH or MANAGER? Answer with one word.
        """;
    static final String[][] TESTS = {
        {"What time does the yoga class start on Friday?", "RECEPTION"},
        {"I left my shoes in the yoga room.", "RECEPTION"},
        {"My shoulder hurts after boxing. Can I train?", "COACH"},
        {"The coach was late again. I'm not happy.", "MANAGER"},
        {"I was ill in May. Can I have my money back?", "MANAGER"},
        {"Can we film a video in the gym on Sunday?", "MANAGER"},
    };
    static final String EXAMPLES = """

        Message: My class was cancelled. I want a refund.
        Team: MANAGER

        Message: Can I buy a card for ten classes?
        Team: RECEPTION

        Message: My knee hurts when I run. What can I do?
        Team: COACH
        """;

    static String team(Message answer) {
        StringBuilder text = new StringBuilder();
        answer.content().forEach(block ->
            block.text().ifPresent(part -> text.append(part.text())));
        return text.toString();
    }

    static void test(String name, String model, String examples,
                     double inputPrice, double outputPrice) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder lines = new StringBuilder();
            int good = 0;
            double price = 0;
            for (String[] test : TESTS) {
                String message = "\nMessage: " + test[0] + "\nTeam:";
                Message answer = client.messages().create(MessageCreateParams.builder()
                    .model(model)
                    .maxTokens(4000)
                    .addUserMessage(TASK + examples + message)
                    .build());
                boolean ok = team(answer).equals(test[1]);
                if (ok) {
                    good++;
                }
                price += answer.usage().inputTokens() * inputPrice;
                price += answer.usage().outputTokens() * outputPrice;
                lines.append("%s | %s | %s\n"
                    .formatted(ok ? "ok" : "WRONG", team(answer), test[0]));
            }
            lines.append("%s: %d of %d, $%.6f\n"
                .formatted(name, good, TESTS.length, price / 1_000_000));
            Files.writeString(file, lines);
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the small model, without an example
        test("haiku-zero-shot", "claude-haiku-5-5", "", 0.10, 0.50);

        // Step 2: a larger model, without an example
        test("opus-zero-shot", "claude-opus-5-6", "", 4, 20);

        // Step 3: the small model, with three examples
        test("haiku-multi-shot", "claude-haiku-5-5", EXAMPLES, 0.10, 0.50);
    }
}
