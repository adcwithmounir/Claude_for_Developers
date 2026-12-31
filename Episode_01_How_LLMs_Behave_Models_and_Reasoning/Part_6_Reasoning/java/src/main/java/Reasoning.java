import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.OutputConfig;
import com.anthropic.models.messages.ThinkingConfigAdaptive;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Reasoning {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String EASY =
        "Yoga is at 6 pm and boxing is at 7 pm. When is yoga? Answer with the time only.";
    static final String HARD = """
        FitSlot has one room and six classes, one per hour, from 3 pm to 8 pm:
        yoga, boxing, dance, cycling, pilates and stretching.
        Dance is not the first class. Pilates is earlier than yoga.
        Boxing is later than dance, but earlier than yoga.
        Stretching is exactly two hours after cycling. Yoga is not the last class.
        At what time is each class? Answer with the timetable only.""";

    static String ask(String model, String effort, String task, boolean showThinking) {
        MessageCreateParams request = MessageCreateParams.builder()
            .model(model)
            .maxTokens(16000)
            .thinking(ThinkingConfigAdaptive.builder()
                .display(ThinkingConfigAdaptive.Display.SUMMARIZED)
                .build())
            .outputConfig(OutputConfig.builder()
                .effort(OutputConfig.Effort.of(effort))
                .build())
            .addUserMessage(task)
            .build();

        long start = System.currentTimeMillis();
        Message answer = client.messages().create(request);
        double seconds = (System.currentTimeMillis() - start) / 1000.0;

        long written = answer.usage().outputTokens();
        long thinking = answer.usage().outputTokensDetails()
            .map(details -> details.thinkingTokens()).orElse(0L);

        StringBuilder result = new StringBuilder();
        result.append("%s, effort %s | %.1f s | %d tokens, %d for thinking%n"
            .formatted(model, effort, seconds, written, thinking));
        answer.content().forEach(block -> {
            if (showThinking) {
                block.thinking().ifPresent(t -> result.append("[thinking] " + t.thinking() + "\n"));
            }
            block.text().ifPresent(text -> result.append(text.text()));
        });
        return result.toString();
    }

    static void solve(String name, String model, String effort, String task,
            boolean showThinking) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            Files.writeString(file, ask(model, effort, task, showThinking));
        }
        System.out.println("\n" + Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: an easy question
        solve("easy-low", "claude-haiku-5-5", "low", EASY, false);
        solve("easy-high", "claude-haiku-5-5", "high", EASY, false);

        // Step 2: a hard problem
        solve("hard-low", "claude-haiku-5-5", "low", HARD, false);

        // Step 3: more effort, and we read the thinking
        solve("hard-high", "claude-haiku-5-5", "high", HARD, true);

        // Step 4: a larger model
        solve("hard-opus", "claude-opus-5-6", "low", HARD, false);
    }
}
