import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.http.StreamResponse;
import com.anthropic.helpers.MessageAccumulator;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.RawMessageStreamEvent;

public class Streaming {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static MessageCreateParams request = MessageCreateParams.builder()
        .model("claude-haiku-5-5")
        .maxTokens(4000)
        .addUserMessage("Write a welcome message for the new members of a gym, "
            + "in about 150 words. Plain text, short sentences.")
        .build();
    static long start;
    static double first;

    static double seconds() {
        return (System.currentTimeMillis() - start) / 1000.0;
    }

    // Step 1: wait for the complete answer
    static void complete() {
        start = System.currentTimeMillis();
        Message answer = client.messages().create(request);
        double end = seconds();
        answer.content().forEach(block ->
            block.text().ifPresent(text -> System.out.println(text.text())));
        System.out.printf("%ncomplete | first text: %.1f s | end: %.1f s%n%n", end, end);
    }

    // Step 2: read the answer piece by piece
    static void show(String text) {
        if (first == 0) {
            first = seconds();
        }
        System.out.print(text);
        System.out.flush();
    }

    static void streaming() {
        start = System.currentTimeMillis();
        MessageAccumulator all = MessageAccumulator.create();
        try (StreamResponse<RawMessageStreamEvent> stream =
                 client.messages().createStreaming(request)) {
            stream.stream().forEach(event -> {
                all.accumulate(event);
                event.contentBlockDelta().ifPresent(delta ->
                    delta.delta().text().ifPresent(text -> show(text.text())));
            });
        }
        System.out.printf("%n%nstreaming | first text: %.1f s | end: %.1f s%n",
            first, seconds());

        // Step 3: the end of the stream
        Message answer = all.message();
        answer.stopReason().ifPresent(reason ->
            System.out.println("stop reason: " + reason));
        System.out.println("written: " + answer.usage().outputTokens() + " tokens");
    }

    public static void main(String[] args) {
        complete();
        streaming();
    }
}
