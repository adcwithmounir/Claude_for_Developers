import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCountTokensParams;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Usage;
import java.util.List;

public class Tokens {
    public static void main(String[] args) {
        AnthropicClient client = AnthropicOkHttpClient.fromEnv();

        String message = """
            Hi! I'm Sara. Can you book the yoga class
            on Tuesday at 6 pm for me, please?""";

        for (String model : List.of("claude-haiku-4-5", "claude-haiku-5-5")) {
            MessageCountTokensParams question = MessageCountTokensParams.builder()
                .model(model)
                .addUserMessage(message)
                .build();
            long tokens = client.messages().countTokens(question).inputTokens();
            System.out.println(model + ": " + tokens + " tokens");
        }

        MessageCreateParams request = MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(1000)
            .addUserMessage(message)
            .build();
        Usage usage = client.messages().create(request).usage();
        System.out.println("sent: " + usage.inputTokens());
        System.out.println("written by Claude: " + usage.outputTokens());

        double price = (usage.inputTokens() * 0.10 + usage.outputTokens() * 0.50) / 1_000_000;
        System.out.printf("price: $%.6f%n", price);
    }
}
