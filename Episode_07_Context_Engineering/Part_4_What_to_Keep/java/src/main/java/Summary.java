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

public class Summary {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static List<BetaMessageParam> readChat() throws IOException {
        List<BetaMessageParam> messages = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("chat.md"))) {
            String[] part = line.split(": ", 2);
            messages.add(part[0].equals("user") ? BetaMessageParam.ofUser(part[1])
                : BetaMessageParam.ofAssistant(part[1]));
        }
        return messages;
    }

    static void ask(String name, List<BetaMessageParam> messages, String question)
            throws IOException {
        Path file = Path.of("summary-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.beta().messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .addBeta(AnthropicBeta.COMPACT_2026_09_04)
                .messages(messages)
                .addUserMessage(question)
                .build());
            var text = new StringBuilder("Q: " + question + "\nA: ");
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, text + "\n");
        }
        System.out.println(Files.readString(file));
    }

    static List<BetaMessageParam> compact(String name, List<BetaMessageParam> messages,
            String instructions) throws IOException {
        Path file = Path.of("summary-" + name + ".json");
        var mapper = ObjectMappers.jsonMapper();
        if (!Files.exists(file)) {
            var answer = client.beta().messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(16000)
                .addBeta(AnthropicBeta.COMPACT_2026_09_04)
                .messages(messages)
                .compaction(BetaCompactionConfig.builder()
                    .instructions(instructions)
                    .build())
                .build());
            if (!answer.stopReason().get().equals(BetaStopReason.COMPACTION)) {
                throw new IllegalStateException("no summary, keep the history");
            }
            Files.writeString(file, mapper.writeValueAsString(answer));
        }
        var block = mapper.readValue(Files.readString(file), BetaMessage.class);
        String text = block.content().get(0).asCompaction().content().get();
        System.out.println("--- " + name + "\n" + text + "\n");
        return List.of(block.toParam());
    }

    public static void main(String[] args) throws IOException {
        // Step 1: an instruction that says almost nothing
        List<BetaMessageParam> chat = readChat();
        String bookings = "Which classes did I book? Give the day and the hour.";
        var vague = compact("vague", chat, "Say in one sentence what we talked about.");
        ask("vague", vague, bookings);

        // Step 2: we say what to keep
        String keep = """
            Write a summary for the next assistant of the gym.
            Keep the health problems, the decisions, the bookings with day and hour,
            the prices, and each error with its solution.
            One short line for each fact, no title. Don't call any tool.""";
        var precise = compact("precise", chat, keep);
        ask("precise", precise, bookings);

        // Step 3: the last messages stay word for word
        String last = "What was my last message before this one? Copy it exactly.";
        ask("no-tail", precise, last);
        int cut = chat.size() - 4;
        var messages = new ArrayList<>(compact("older", chat.subList(0, cut), keep));
        messages.addAll(chat.subList(cut, chat.size()));
        ask("tail", messages, last);
    }
}
