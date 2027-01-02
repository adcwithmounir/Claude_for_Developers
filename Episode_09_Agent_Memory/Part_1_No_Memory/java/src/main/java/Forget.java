import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCountTokensParams;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.MessageParam;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Forget {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static List<MessageParam> readVisits() throws IOException {
        List<MessageParam> messages = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("sessions.md"))) {
            String[] part = line.split(": ", 2);
            if (part[0].equals("user")) {
                messages.add(MessageParam.ofUser(part[1]));
            } else if (part[0].equals("assistant")) {
                messages.add(MessageParam.ofAssistant(part[1]));
            }
        }
        return messages;
    }

    static void ask(String name, List<MessageParam> past) throws IOException {
        Path file = Path.of("forget-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .messages(past)
                .addUserMessage("Hi, it's Sara. Which class did I book? "
                    + "And can I do boxing? Two short sentences.")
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
        // Step 1: a new conversation, with nothing before
        ask("nothing", List.of());

        // Step 2: we send the four old visits again
        List<MessageParam> visits = readVisits();
        ask("everything", visits);

        // Step 3: the same customer, after one hundred visits
        List<MessageParam> many = new ArrayList<>();
        for (int i = 0; i < 25; i++) {
            many.addAll(visits);
        }
        Path file = Path.of("forget-100.txt");
        if (!Files.exists(file)) {
            var count = client.messages().countTokens(MessageCountTokensParams.builder()
                .model("claude-haiku-5-5")
                .messages(many)
                .build());
            Files.writeString(file, "" + count.inputTokens());
        }
        System.out.println("100 visits: " + Files.readString(file) + " tokens");
    }
}
