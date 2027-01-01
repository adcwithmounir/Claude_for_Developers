import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.beta.AnthropicBeta;
import com.anthropic.models.beta.messages.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Prune {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final List<String> DAYS =
        List.of("Monday", "Tuesday", "Wednesday", "Thursday", "Friday");
    static final List<String> SPORTS =
        List.of("yoga", "boxing", "cycling", "pilates", "swimming");
    static final BetaTool TOOL = BetaTool.builder()
        .name("get_timetable")
        .description("All the classes of the gym for one day, with their hours.")
        .inputSchema(BetaTool.InputSchema.builder()
            .properties(JsonValue.from(Map.of(
                "day", Map.of("type", "string", "enum", DAYS))))
            .addRequired("day")
            .build())
        .build();

    static String timetable(String day) {
        StringBuilder lines = new StringBuilder();
        for (int hour = 7; hour < 22; hour++) {
            String sport = SPORTS.get((hour + DAYS.indexOf(day)) % 5);
            lines.append(hour + ":00 | " + sport + " | room 2 | 12 places | towel\n");
        }
        return lines.toString();
    }

    static MessageCreateParams.Builder history(int keep) {
        var request = MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(4000)
            .addTool(TOOL)
            .addUserMessage("Read the timetable of the week.");
        for (String day : DAYS) {
            boolean old = DAYS.indexOf(day) < DAYS.size() - keep;
            String text = old ? "[removed: call the tool again]" : timetable(day);
            request.addAssistantMessageOfContentBlockParams(List.of(
                BetaContentBlockParam.ofToolUse(BetaToolUseBlockParam.builder()
                    .id("call_" + day)
                    .name("get_timetable")
                    .input(JsonValue.from(Map.of("day", day)))
                    .build())));
            request.addUserMessageOfContentBlockParams(List.of(
                BetaContentBlockParam.ofToolResult(BetaToolResultBlockParam.builder()
                    .toolUseId("call_" + day)
                    .content(text)
                    .build())));
        }
        return request.addAssistantMessage("I read the five days.");
    }

    static void ask(String name, String question, MessageCreateParams.Builder request)
            throws IOException {
        Path file = Path.of("prune-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.beta().messages().create(
                request.addUserMessage(question).build());
            var text = new StringBuilder(
                name + ": " + answer.usage().inputTokens() + " input tokens\n");
            if (answer.contextManagement().isPresent()) {
                for (var edit : answer.contextManagement().get().appliedEdits()) {
                    text.append("cleared: " + edit.clearedInputTokens() + " tokens\n");
                }
            }
            for (var block : answer.content()) {
                block.text().ifPresent(part -> text.append(part.text() + "\n"));
                block.toolUse().ifPresent(call ->
                    text.append("Claude calls the tool: " + call._input() + "\n"));
            }
            Files.writeString(file, text);
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the five results are in the history
        String friday = "At what time is the first yoga on Friday? One short sentence.";
        ask("full", friday, history(5));

        // Step 2: our code keeps only the last result
        ask("pruned", friday, history(1));

        // Step 3: the API does it for us, and we ask about an old day
        String monday = "At what time is the first yoga on Monday? One short sentence.";
        ask("server", monday, history(5)
            .addBeta(AnthropicBeta.CONTEXT_MANAGEMENT_2025_06_27)
            .contextManagement(BetaContextManagementConfig.builder()
                .addEdit(BetaClearToolUses20250919Edit.builder()
                    .trigger(BetaToolUsesTrigger.of(3))
                    .keep(BetaToolUsesKeep.of(1))
                    .build())
                .build()));
    }
}
