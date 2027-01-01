import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.beta.AnthropicBeta;
import com.anthropic.models.beta.messages.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Compact {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String QUESTION =
        "Which two sports must I avoid, and why? One short sentence.";

    static List<BetaMessageParam> readChat() throws IOException {
        List<BetaMessageParam> messages = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("chat.md"))) {
            String[] part = line.split(": ", 2);
            messages.add(part[0].equals("user") ? BetaMessageParam.ofUser(part[1])
                : BetaMessageParam.ofAssistant(part[1]));
        }
        return messages;
    }

    static void ask(String name, List<BetaMessageParam> messages) throws IOException {
        Path file = Path.of("compact-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.beta().messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .addBeta(AnthropicBeta.COMPACT_2026_09_04)
                .messages(messages)
                .addUserMessage(QUESTION)
                .build());
            var text = new StringBuilder(
                name + ": " + answer.usage().inputTokens() + " input tokens\n");
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, text + "\n");
        }
        System.out.println(Files.readString(file));
    }

    static BetaMessage compact(List<BetaMessageParam> messages) throws IOException {
        Path file = Path.of("compact-block.json");
        var mapper = ObjectMappers.jsonMapper();
        if (!Files.exists(file)) {
            var answer = client.beta().messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(16000)
                .addBeta(AnthropicBeta.COMPACT_2026_09_04)
                .messages(messages)
                .compaction(BetaCompactionConfig.builder().build())
                .build());
            if (!answer.stopReason().get().equals(BetaStopReason.COMPACTION)) {
                throw new IllegalStateException("no summary, keep the history");
            }
            Files.writeString(file, mapper.writeValueAsString(answer));
        }
        return mapper.readValue(Files.readString(file), BetaMessage.class);
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the complete conversation
        List<BetaMessageParam> chat = readChat();
        ask("full", chat);

        // Step 2: the API writes a summary
        BetaMessage block = compact(chat);
        System.out.println(chat.size() + " messages before, 1 message after");
        String text = block.content().get(0).asCompaction().content().get();
        System.out.println(text.substring(0, Math.min(900, text.length())) + "\n");

        // Step 3: we continue with the summary
        ask("summary", List.of(block.toParam()));
    }
}
