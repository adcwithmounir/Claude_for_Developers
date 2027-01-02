import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Stop {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String PLAN = "Make a training plan for 4 weeks, with 3 exercises "
        + "for each week. Plain text, and a title before each week: Week 1, Week 2.";
    static final String QUESTION = "What is the first exercise of week 1? "
        + "Answer in one short sentence.";

    static MessageCreateParams.Builder request() {
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(4000);
    }

    static String read(String name, MessageCreateParams params, String stop)
            throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder text = new StringBuilder();
            try (var stream = client.messages().createStreaming(params)) {
                for (var event : stream) {
                    event.contentBlockDelta().flatMap(part -> part.delta().text())
                        .ifPresent(part -> text.append(part.text()));
                    if (text.indexOf(stop) > 0) {
                        break; // the user clicks on Stop
                    }
                }
            }
            Files.writeString(file, text.toString().strip());
        }
        return Files.readString(file);
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the user stops the answer at week 2
        String plan = read("plan", request().addUserMessage(PLAN).build(), "Week 2");
        System.out.println(plan);

        // Step 2: a question, without the plan in the history
        System.out.println("\n--- forgotten");
        System.out.println(read("forgotten", request()
            .addUserMessage(PLAN)
            .addUserMessage(QUESTION).build(), "(no stop)"));

        // Step 3: the same question, with the plan and a note
        System.out.println("\n--- kept");
        System.out.println(read("kept", request()
            .addUserMessage(PLAN)
            .addAssistantMessage(plan + "\n(The user stopped this answer here.)")
            .addUserMessage(QUESTION).build(), "(no stop)"));
    }
}
