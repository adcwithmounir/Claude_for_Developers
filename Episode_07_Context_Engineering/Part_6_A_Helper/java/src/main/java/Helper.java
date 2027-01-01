import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.MessageParam;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Helper {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static String ask(String name, List<MessageParam> messages) throws IOException {
        Path file = Path.of("helper-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .messages(messages)
                .build());
            var text = new StringBuilder(
                name + ": " + answer.usage().inputTokens() + " input tokens\n");
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, text);
        }
        System.out.println(Files.readString(file) + "\n");
        return Files.readString(file).split("\n", 2)[1];
    }

    public static void main(String[] args) throws IOException {
        // Step 1: everything in the main conversation
        String reviews = Files.readString(Path.of("reviews.md"));
        String question = "Which problem do we repair first? One short sentence.";
        ask("alone", List.of(MessageParam.ofUser(reviews + "\n" + question)));

        // Step 2: the helper reads, and writes a short report
        String task = """
            You read the reviews of a gym for another assistant.
            Find the three problems that come back the most.
            For each one, write one line: the problem, and one short example.
            Write only these three lines.

            """;
        String report = ask("report", List.of(MessageParam.ofUser(task + reviews)));

        // Step 3: the main conversation gets only the report
        List<MessageParam> main = new ArrayList<>();
        main.add(MessageParam.ofUser(
            "The report of our helper:\n" + report + "\n\n" + question));
        String answer = ask("main", main);
        main.add(MessageParam.ofAssistant(answer));
        main.add(MessageParam.ofUser("And what did Nina write? One short sentence."));
        ask("nina", main);
    }
}
