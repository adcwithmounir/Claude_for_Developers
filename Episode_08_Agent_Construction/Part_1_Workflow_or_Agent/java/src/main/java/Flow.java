import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Flow {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String SORT = """
        Sort the message of a customer of our gym.
        Answer with one word only: price, cancel, or other.""";
    static final String CANCEL = """
        Answer the customer of our gym in one short sentence.
        Our rule: a class can be cancelled for free, up to 4 hours before.""";

    static String ask(String name, String system, String message) throws IOException {
        Path file = Path.of("flow-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(system)
                .addUserMessage(message)
                .build());
            var text = new StringBuilder();
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, text);
        }
        return Files.readString(file);
    }

    static void workflow(int number) throws IOException {
        List<String> messages = Files.readAllLines(Path.of("messages.md"));
        String message = messages.get(number - 1);
        System.out.println("message: " + message);
        String kind = ask("sort-" + number, SORT, message).strip().toLowerCase();
        System.out.println("step 1, Claude sorts: " + kind);
        switch (kind) {
            case "price" ->
                System.out.println("step 2, our text: 80 euros for ten classes.");
            case "cancel" ->
                System.out.println("step 2, Claude writes: "
                    + ask("write-" + number, CANCEL, message));
            default ->
                System.out.println("step 2, a person: this message is not in our plan");
        }
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        // Step 1: Claude sorts the message
        workflow(1);

        // Step 2: our code chooses the next step
        workflow(2);

        // Step 3: a message that we did not plan
        workflow(3);
    }
}
