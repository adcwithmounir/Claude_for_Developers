import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.errors.BadRequestException;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.ThinkingConfigAdaptive;
import com.anthropic.models.messages.ThinkingConfigDisabled;
import com.anthropic.models.messages.ThinkingConfigEnabled;
import com.anthropic.models.messages.ThinkingConfigParam;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Thinking {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String LABEL = """
        Is this message about a BOOKING or a PAYMENT? Answer with one word.
        I paid twice in May!""";
    static final ThinkingConfigParam BUDGET = ThinkingConfigParam.ofEnabled(
        ThinkingConfigEnabled.builder().budgetTokens(2000).build());
    static final ThinkingConfigParam OFF = ThinkingConfigParam.ofDisabled(
        ThinkingConfigDisabled.builder().build());
    static final ThinkingConfigParam ON = ThinkingConfigParam.ofAdaptive(
        ThinkingConfigAdaptive.builder().build());
    static final String PRICE = """
        Sara comes every Tuesday and every Friday, from January 4 to March 31, 2027.
        January 4 is a Monday. The gym is closed from February 8 to February 21.
        One class costs 11 euros. A card for 10 classes costs 85 euros.
        What is the lowest price for all her classes? Answer with the number only.""";

    static Message ask(String task, ThinkingConfigParam thinking) {
        return client.messages().create(MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(16000)
            .thinking(thinking)
            .addUserMessage(task)
            .build());
    }

    static void compare(String name, String task, String expected,
                        ThinkingConfigParam thinking) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            List<String> answers = new ArrayList<>();
            long written = 0, thought = 0;
            for (int i = 0; i < 5; i++) {
                Message answer = ask(task, thinking);
                StringBuilder text = new StringBuilder();
                answer.content().forEach(block ->
                    block.text().ifPresent(part -> text.append(part.text())));
                answers.add(text.toString());
                written += answer.usage().outputTokens();
                thought += answer.usage().outputTokensDetails()
                    .map(details -> details.thinkingTokens()).orElse(0L);
            }
            String starts = answers.stream()
                .map(text -> text.strip().replaceAll("\\s+", " "))
                .map(text -> text.substring(0, Math.min(30, text.length())))
                .collect(Collectors.joining(" | "));
            Files.writeString(file, """
                --- %s: %d of 5 correct
                answers: %s
                written: %d tokens, %d for thinking
                """.formatted(name, Collections.frequency(answers, expected),
                    starts, written, thought));
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the old setting, a fixed budget
        Path file = Path.of("budget.txt");
        if (!Files.exists(file)) {
            try {
                ask(LABEL, BUDGET);
                Files.writeString(file, "accepted");
            } catch (BadRequestException error) {
                Files.writeString(file, "error " + error.getMessage());
            }
        }
        System.out.println(Files.readString(file) + "\n");

        // Step 2: a simple task, without and with thinking
        compare("label-off", LABEL, "PAYMENT", OFF);
        compare("label-on", LABEL, "PAYMENT", ON);

        // Step 3: a problem with several steps
        compare("price-off", PRICE, "181", OFF);
        compare("price-on", PRICE, "181", ON);
    }
}
