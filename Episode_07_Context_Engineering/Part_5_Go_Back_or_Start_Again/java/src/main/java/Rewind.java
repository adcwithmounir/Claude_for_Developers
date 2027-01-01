import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.MessageParam;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Rewind {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static String ask(String name, List<MessageParam> messages) throws IOException {
        Path file = Path.of("rewind-" + name + ".txt");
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
        // Step 1: the wrong way, and we go on
        List<MessageParam> history = new ArrayList<>();
        history.add(MessageParam.ofUser("""
            Give me three exercises for the legs, with the machines of the gym. \
            One short line each, no title."""));
        String plan = ask("machines", history);
        history.add(MessageParam.ofAssistant(plan));
        history.add(MessageParam.ofUser("""
            Sorry, I'm at home today, without any machine. \
            Three other exercises, please."""));
        ask("continue", history);

        // Step 2: back to the start, with a better first message
        ask("rewind", List.of(MessageParam.ofUser("""
            Give me three exercises for the legs, at home, without any machine. \
            One short line each, no title.""")));

        // Step 3: a new subject, a new conversation
        String question = "Boxing or yoga for me tomorrow? One short sentence.";
        ask("empty", List.of(MessageParam.ofUser(question)));
        String note = """
            What we know about this customer:
            Sara, left knee problem, no jumps. Yoga with Lea on Tuesday.

            """;
        ask("note", List.of(MessageParam.ofUser(note + question)));
    }
}
