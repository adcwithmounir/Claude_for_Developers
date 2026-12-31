import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.errors.BadRequestException;
import com.anthropic.models.messages.MessageCreateParams;

public class Sampling {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static MessageCreateParams.Builder request(String prompt) {
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(2000)
            .addUserMessage(prompt);
    }

    static void ask(MessageCreateParams request) {
        client.messages().create(request).content().forEach(block ->
            block.text().ifPresent(text -> System.out.println("- " + text.text())));
    }

    public static void main(String[] args) {
        String open = "Write one slogan of five words for FitSlot, a gym booking app.";
        for (int i = 0; i < 5; i++) {
            ask(request(open).build());
        }

        try {
            ask(request(open).putAdditionalBodyProperty("temperature", JsonValue.from(0)).build());
        } catch (BadRequestException e) {
            System.out.println("error " + e.statusCode() + ": " + e.apiMessage().get());
        }

        String closed = """
            Classify this message: "I paid twice for my yoga class."
            Answer with one word only: BOOKING, PAYMENT or OTHER.""";
        for (int i = 0; i < 5; i++) {
            ask(request(closed).build());
        }
    }
}
