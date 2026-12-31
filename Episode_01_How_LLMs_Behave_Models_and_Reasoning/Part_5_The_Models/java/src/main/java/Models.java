import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Models {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String TASK = """
        FitSlot rule: a refund is possible until 12 hours before the class.
        Sara's class is on Tuesday at 6 pm. She cancelled on Tuesday at 7 am.
        Can she get a refund? Answer in one short sentence.""";

    static String ask(String model, double input, double output) {
        MessageCreateParams request = MessageCreateParams.builder()
            .model(model)
            .maxTokens(4000)
            .addUserMessage(TASK)
            .build();

        long start = System.currentTimeMillis();
        Message answer = client.messages().create(request);
        double seconds = (System.currentTimeMillis() - start) / 1000.0;

        long sent = answer.usage().inputTokens();
        long written = answer.usage().outputTokens();
        double price = (sent * input + written * output) / 1_000_000;

        StringBuilder result = new StringBuilder();
        result.append("%s | %.1f s | %d + %d tokens | $%.6f%n"
            .formatted(model, seconds, sent, written, price));
        result.append("100,000 messages: $%.0f%n".formatted(price * 100_000));
        answer.content().forEach(block ->
            block.text().ifPresent(text -> result.append(text.text())));
        return result.toString();
    }

    static void compare(String model, double input, double output) throws IOException {
        Path file = Path.of(model + ".txt");
        if (!Files.exists(file)) {
            Files.writeString(file, ask(model, input, output));
        }
        System.out.println("\n" + Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the models we can use
        client.models().list().data().forEach(model ->
            System.out.println(model.id()));

        // Step 2: the smallest model
        compare("claude-haiku-5-5", 0.10, 0.50);

        // Step 3: the three other models
        compare("claude-sonnet-5-6", 2, 10);
        compare("claude-opus-5-6", 4, 20);
        compare("claude-fable-5-2", 8, 40);
    }
}
