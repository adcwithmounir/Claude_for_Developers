import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.http.StreamResponse;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.batches.BatchCreateParams;
import com.anthropic.models.messages.batches.MessageBatch;
import com.anthropic.models.messages.batches.MessageBatchIndividualResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Batch {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final List<String> MESSAGES = List.of(
        "What time does the gym open on Sunday?",
        "I forgot my towel in the yoga room.",
        "Can I bring a friend to the boxing class?",
        "Is there a class for beginners?",
        "I can't come tonight. Can you cancel my class?");
    static long sent, written;

    static BatchCreateParams.Request request(int number) {
        return BatchCreateParams.Request.builder()
            .customId("message-" + number)
            .params(BatchCreateParams.Request.Params.builder()
                .model("claude-haiku-5-5")
                .maxTokens(2000)
                .addUserMessage("You work at the reception of a gym. Write a short, "
                    + "friendly reply, in one sentence.\nMessage: "
                    + MESSAGES.get(number - 1))
                .build())
            .build();
    }

    static void show(String id, Message answer) {
        answer.content().forEach(block ->
            block.text().ifPresent(text -> System.out.println(id + ": " + text.text())));
        sent += answer.usage().inputTokens();
        written += answer.usage().outputTokens();
    }

    public static void main(String[] args) throws Exception {
        // Step 1: send all the requests, only once
        Path file = Path.of("batch-id.txt");
        if (!Files.exists(file)) {
            BatchCreateParams.Builder requests = BatchCreateParams.builder();
            for (int number = 1; number <= MESSAGES.size(); number++) {
                requests.addRequest(request(number));
            }
            MessageBatch batch = client.messages().batches().create(requests.build());
            Files.writeString(file, batch.id());
        }
        String batchId = Files.readString(file);
        System.out.println("batch: " + batchId);

        // Step 2: wait for the end
        MessageBatch batch = client.messages().batches().retrieve(batchId);
        while (!batch.processingStatus().equals(MessageBatch.ProcessingStatus.ENDED)) {
            System.out.println("status: " + batch.processingStatus());
            Thread.sleep(30_000);
            batch = client.messages().batches().retrieve(batchId);
        }
        System.out.println("status: " + batch.processingStatus());
        System.out.println("succeeded: " + batch.requestCounts().succeeded());

        // Step 3: read the results
        try (StreamResponse<MessageBatchIndividualResponse> results =
                 client.messages().batches().resultsStreaming(batchId)) {
            results.stream().forEach(result -> {
                if (result.result().isSucceeded()) {
                    show(result.customId(), result.result().asSucceeded().message());
                } else {
                    System.out.println(result.customId() + ": not succeeded");
                }
            });
        }
        double normal = (sent * 0.10 + written * 0.50) / 1_000_000;
        System.out.printf("normal price: $%.6f | batch price: $%.6f%n",
            normal, normal / 2);
    }
}
