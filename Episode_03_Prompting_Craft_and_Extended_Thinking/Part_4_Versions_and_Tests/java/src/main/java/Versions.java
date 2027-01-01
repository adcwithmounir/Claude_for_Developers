import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Versions {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    record Case(String message, String expected) {}

    static final String V1 = """
        Which action must the app do for this message?
        BOOK, CANCEL, MOVE or HUMAN? Answer with one word.""";
    static final List<Case> TESTS = new ArrayList<>(List.of(
        new Case("One place for yoga on Monday, please.", "BOOK"),
        new Case("I can't come to boxing tomorrow, sorry.", "CANCEL"),
        new Case("Can I do pilates on Friday instead of Thursday?", "MOVE"),
        new Case("The coach was not friendly with me.", "HUMAN")));
    static final String V2 = V1 + """

        Use HUMAN also in these two cases:
        - the message asks for two different things
        - the type of class is not written in the message""";

    static void test(String name, String prompt) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder result = new StringBuilder("--- " + name + "\n");
            int good = 0;
            for (Case test : TESTS) {
                Message answer = client.messages().create(MessageCreateParams.builder()
                    .model("claude-haiku-5-5")
                    .maxTokens(4000)
                    .system(prompt)
                    .addUserMessage(test.message())
                    .build());
                StringBuilder action = new StringBuilder();
                answer.content().forEach(block ->
                    block.text().ifPresent(part -> action.append(part.text())));
                boolean ok = action.toString().equals(test.expected());
                good += ok ? 1 : 0;
                result.append("%s | %s, expected %s | %s\n".formatted(
                    ok ? "ok" : "FAILED", action, test.expected(), test.message()));
            }
            String ready = good == TESTS.size() ? "READY" : "NOT READY";
            result.append("%d of %d: %s\n".formatted(good, TESTS.size(), ready));
            Files.writeString(file, result);
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the first version, and its tests
        test("v1", V1);

        // Step 2: two real messages that caused a problem
        TESTS.add(new Case(
            "Cancel my dance class, and book yoga for my sister.", "HUMAN"));
        TESTS.add(new Case("Book the class with Tom for me.", "HUMAN"));
        test("v1-new-tests", V1);

        // Step 3: one new rule, and all the tests again
        test("v2", V2);
    }
}
