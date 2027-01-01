import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.messages.ContentBlock;
import com.anthropic.models.messages.ContentBlockParam;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.StopReason;
import com.anthropic.models.messages.Tool;
import com.anthropic.models.messages.ToolResultBlockParam;
import com.anthropic.models.messages.ToolUseBlock;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;

public class Results {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final Tool TOOL = Tool.builder()
        .name("get_classes")
        .description("Get the classes of the gym for one day, with the free places.")
        .inputSchema(Tool.InputSchema.builder()
            .properties(JsonValue.from(Map.of("day",
                Map.of("type", "string", "description", "In small letters: monday"))))
            .addRequired("day")
            .build())
        .build();

    static void chat(String name, String question,
                     UnaryOperator<String> run) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder log = new StringBuilder("--- " + name + "\n");
            long tokens = 0;
            var request = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system("Answer in two short sentences at most, in plain text.")
                .addTool(TOOL)
                .addUserMessage(question);
            for (int turn = 0; turn < 5; turn++) {
                Message answer = client.messages().create(request.build());
                tokens += answer.usage().inputTokens();
                request.addMessage(answer);
                answer.content().forEach(block -> block.text().ifPresent(part ->
                    log.append("claude: ").append(part.text()).append("\n")));
                if (!answer.stopReason().get().equals(StopReason.TOOL_USE)) break;
                List<ContentBlockParam> results = new ArrayList<>();
                for (ContentBlock block : answer.content()) {
                    if (!block.isToolUse()) continue;
                    ToolUseBlock call = block.asToolUse();
                    String day = (String) call._input().convert(Map.class).get("day");
                    var result = ToolResultBlockParam.builder().toolUseId(call.id());
                    String text;
                    try {
                        text = run.apply(day);
                    } catch (IllegalArgumentException error) {
                        text = error.getMessage();
                        result.isError(true);
                    }
                    results.add(ContentBlockParam.ofToolResult(
                        result.content(text).build()));
                    log.append("tool: %s -> %s\n".formatted(day,
                        text.substring(0, Math.min(120, text.length()))));
                }
                request.addUserMessageOfContentBlockParams(results);
            }
            Files.writeString(file, log + "input: " + tokens + " tokens\n");
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the tool returns everything that is in the database
        List<String> names = List.of(
            "yoga", "boxing", "dance", "pilates", "cycling", "stretching");
        StringBuilder rows = new StringBuilder(), useful = new StringBuilder();
        for (int i = 0; i < names.size(); i++) {
            int hour = 15 + i, capacity = 20, booked = i % 2 == 1 ? 20 : 14 + i;
            rows.append("""
                {"class_uuid": "8f14e45f-ceea-467f-a8d1-00000000000%d",
                 "room_uuid": "c9f0f895-fb98-4b91-99f4-00000000000%d",
                 "created_at": "2026-09-01T08:00:00.000Z",
                 "updated_at": "2026-12-15T17:42:10.000Z", "sync_status": 3,
                 "name": "%s", "hour": %d, "capacity": %d, "booked": %d}
                """.formatted(i, i, names.get(i), hour, capacity, booked));
            useful.append("%s, %d:00, %d free places; ".formatted(
                names.get(i), hour, capacity - booked));
        }
        String question = "Which classes still have a free place on Friday?";
        chat("everything", question, day -> rows.toString());

        // Step 2: the tool returns only what Claude needs
        chat("useful", question, day -> useful.toString());

        // Step 3: an error without a reason, then an error that helps
        String weekend =
            "I want to come this Sunday. Which classes can I take? If not, the day before.";
        chat("bad-error", weekend, day -> {
            throw new IllegalArgumentException("error 500");
        });
        chat("good-error", weekend, day -> {
            if (day.equals("sunday")) throw new IllegalArgumentException(
                "Closed on Sunday. Ask for another day, monday to saturday.");
            return useful.toString();
        });
    }
}
