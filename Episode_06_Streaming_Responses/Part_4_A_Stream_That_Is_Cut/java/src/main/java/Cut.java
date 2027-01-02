import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Cut {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static ObjectMapper json = new ObjectMapper();
    static final MessageCreateParams REQUEST = MessageCreateParams.builder()
        .model("claude-haiku-5-5")
        .maxTokens(4000)
        .system("You answer for a gym. The rule: a customer can always cancel, "
            + "but less than 4 hours before the class, the price is lost. "
            + "Say first if it is possible, then the price. Two short sentences.")
        .addUserMessage("My yoga class is at 6 pm. Can I cancel it at 4 pm?")
        .build();

    record Answer(String text, boolean complete) {}

    static Answer read(int attempt) throws IOException {
        Path file = Path.of("attempt-" + attempt + ".json");
        if (!Files.exists(file)) {
            StringBuilder text = new StringBuilder();
            boolean complete = false;
            try (var stream = client.messages().createStreaming(REQUEST)) {
                for (var event : stream) {
                    event.contentBlockDelta().flatMap(part -> part.delta().text())
                        .ifPresent(part -> text.append(part.text()));
                    if (attempt == 1 && text.length() > 18) {
                        break; // the network is cut, only for our test
                    }
                    if (event.isMessageStop()) {
                        complete = true;
                    }
                }
            }
            json.writeValue(file.toFile(), new Answer(text.toString(), complete));
        }
        return json.readValue(file.toFile(), Answer.class);
    }

    public static void main(String[] args) throws Exception {
        // Step 1: the loop is finished, so we show the answer
        Answer answer = read(1);
        System.out.println("customer sees: " + answer.text());

        // Step 2: is the message finished too?
        System.out.println("complete: " + answer.complete());

        // Step 3: throw it away, and ask again
        for (int attempt = 1; attempt <= 3; attempt++) {
            answer = read(attempt);
            System.out.println("attempt " + attempt + ": " + answer.complete());
            if (answer.complete()) {
                System.out.println("customer sees: " + answer.text());
                break;
            }
            Thread.sleep(1000L * attempt);
        }
    }
}
