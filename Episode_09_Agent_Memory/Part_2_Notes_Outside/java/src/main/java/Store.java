import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Store {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final Path FOLDER = Path.of("notes");

    static void save(String customer, List<String> facts) throws IOException {
        Files.createDirectories(FOLDER);
        Files.write(FOLDER.resolve(customer + ".txt"), facts);
    }

    static String load(String customer, String topic) throws IOException {
        Path file = FOLDER.resolve(customer + ".txt");
        if (!Files.exists(file)) {
            return "We have no notes about this customer.";
        }
        List<String> facts = Files.readAllLines(file).stream()
            .filter(fact -> fact.startsWith(topic))
            .toList();
        return String.join("\n", facts);
    }

    static void ask(String name, String notes, String question) throws IOException {
        Path file = Path.of("store-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system("You are the assistant of a gym. Answer in one short sentence.\n"
                    + "Our notes about this customer:\n<notes>\n" + notes + "\n</notes>")
                .addUserMessage(question)
                .build());
            var text = new StringBuilder(
                name + ": " + answer.usage().inputTokens() + " input tokens\n");
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, text + "\n");
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: at the end of a visit, we save the facts
        save("customer-17", List.of(
            "health: left knee, no jumps",
            "booking: pilates, Thursday at 19:00",
            "payment: ten-class card",
            "contact: email, never by phone"));
        System.out.println(load("customer-17", "") + "\n");

        // Step 2: a new conversation, for two different customers
        String question = "Can I do the boxing class tonight?";
        ask("sara", load("customer-17", ""), question);
        ask("nina", load("customer-42", ""), question);

        // Step 3: only the notes that we need
        ask("health", load("customer-17", "health"), question);
    }
}
