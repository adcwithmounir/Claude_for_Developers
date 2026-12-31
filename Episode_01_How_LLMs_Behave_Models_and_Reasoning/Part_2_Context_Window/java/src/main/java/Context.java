import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.errors.BadRequestException;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCountTokensParams;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.MessageParam;
import java.util.ArrayList;
import java.util.List;

public class Context {
    static final String MODEL = "claude-haiku-4-5";
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static String ask(List<MessageParam> messages, long maxTokens) {
        MessageCreateParams request = MessageCreateParams.builder()
            .model(MODEL)
            .maxTokens(maxTokens)
            .messages(messages)
            .build();
        Message answer = client.messages().create(request);
        System.out.println("sent: " + answer.usage().inputTokens()
            + ", stop reason: " + answer.stopReason().get());
        return answer.content().get(0).asText().text();
    }

    public static void main(String[] args) {
        // 1. The history grows
        List<MessageParam> history = new ArrayList<>();
        for (String question : List.of(
                "Hi, I'm Sara. Which class is good for a beginner?",
                "Is it hard for my back?",
                "What is my name?")) {
            history.add(MessageParam.ofUser(question));
            String text = ask(history, 300);
            history.add(MessageParam.ofAssistant(text));
            System.out.println(text);
        }

        // 2. Keep only the last question
        List<MessageParam> trimmed = List.of(history.get(4));
        System.out.println(ask(trimmed, 300));

        // 3. Too large
        String line = "Yoga class, Tuesday, 6 pm, 12 places.\n";
        MessageCountTokensParams sample = MessageCountTokensParams.builder()
            .model(MODEL)
            .addUserMessage(line.repeat(1000))
            .build();
        long tokens = client.messages().countTokens(sample).inputTokens();
        int lines = (int) (199_000 * 1000 / tokens);
        try {
            ask(List.of(MessageParam.ofUser(line.repeat(lines * 2))), 300);
        } catch (BadRequestException e) {
            System.out.println("error " + e.statusCode() + ": " + e.apiMessage().get());
        }

        // 4. The answer is cut
        String task = "Write a story about a yoga class.";
        System.out.println(ask(List.of(MessageParam.ofUser(task)), 50));
    }
}
