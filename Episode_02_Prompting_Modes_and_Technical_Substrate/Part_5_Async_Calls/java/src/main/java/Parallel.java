import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Parallel {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final List<String> MESSAGES = List.of(
        "What time does the gym open on Sunday?",
        "I forgot my towel in the yoga room.",
        "Can I bring a friend to the boxing class?",
        "Is there a class for beginners?",
        "I can't come tonight. Can you cancel my class?");

    static MessageCreateParams request(String message) {
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(2000)
            .addUserMessage("You work at the reception of a gym. Write a short, "
                + "friendly reply, in one sentence.\nMessage: " + message)
            .build();
    }

    static void show(Message answer) {
        answer.content().forEach(block ->
            block.text().ifPresent(text -> System.out.println("- " + text.text())));
    }

    // Step 1: one after the other
    static void oneByOne() {
        long start = System.currentTimeMillis();
        for (String message : MESSAGES) {
            show(client.messages().create(request(message)));
        }
        double seconds = (System.currentTimeMillis() - start) / 1000.0;
        System.out.printf("one by one: %.1f s%n%n", seconds);
    }

    // Step 2: all at the same time
    static void together() {
        long start = System.currentTimeMillis();
        List<CompletableFuture<Message>> calls = MESSAGES.stream()
            .map(message -> client.async().messages().create(request(message)))
            .toList();
        for (CompletableFuture<Message> call : calls) {
            show(call.join());
        }
        double seconds = (System.currentTimeMillis() - start) / 1000.0;
        System.out.printf("together: %.1f s%n", seconds);
    }

    public static void main(String[] args) {
        oneByOne();
        together();
        client.close();
    }
}
