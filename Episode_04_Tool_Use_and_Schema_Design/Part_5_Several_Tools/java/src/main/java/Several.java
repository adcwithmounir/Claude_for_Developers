import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.messages.ContentBlockParam;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.StopReason;
import com.anthropic.models.messages.Tool;
import com.anthropic.models.messages.ToolChoiceAuto;
import com.anthropic.models.messages.ToolResultBlockParam;
import com.anthropic.models.messages.ToolUseBlock;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Several {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final Map<String, Integer> PLACES = Map.of("yoga", 2, "boxing", 0, "dance", 6);

    static Tool tool(String name, String description) {
        return Tool.builder()
            .name(name)
            .description(description)
            .inputSchema(Tool.InputSchema.builder()
                .properties(JsonValue.from(Map.of("name", Map.of(
                    "type", "string", "enum", List.of("yoga", "boxing", "dance")))))
                .addRequired("name")
                .build())
            .build();
    }

    static String run(String tool, String name) {
        if (tool.equals("get_places")) {
            return name + ": " + PLACES.get(name) + " free places";
        }
        return name + ": booked, number B-" + name.length() + "7";
    }

    static void chat(String name, String question, boolean oneByOne) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder log = new StringBuilder("--- " + name + "\n");
            long tokens = 0;
            var request = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system("Answer in one short sentence, in plain text.")
                .addTool(tool("get_places",
                    "Get the number of free places in one class of tonight."))
                .addTool(tool("book_class",
                    "Book one place in a class of tonight. Check the free places first."))
                .toolChoice(ToolChoiceAuto.builder()
                    .disableParallelToolUse(oneByOne).build())
                .addUserMessage(question);
            for (int turn = 1; turn < 9; turn++) {
                Message answer = client.messages().create(request.build());
                tokens += answer.usage().inputTokens();
                request.addMessage(answer);
                log.append("request ").append(turn).append(":");
                if (!answer.stopReason().get().equals(StopReason.TOOL_USE)) {
                    answer.content().forEach(block -> block.text().ifPresent(part ->
                        log.append(" ").append(part.text())));
                    break;
                }
                List<ToolUseBlock> calls = answer.content().stream()
                    .flatMap(block -> block.toolUse().stream()).toList();
                List<ContentBlockParam> results = new ArrayList<>();
                for (ToolUseBlock call : calls) {
                    String input = (String) call._input().convert(Map.class).get("name");
                    var result = ToolResultBlockParam.builder()
                        .toolUseId(call.id())
                        .content(run(call.name(), input))
                        .build();
                    results.add(ContentBlockParam.ofToolResult(result));
                    log.append(" %s(%s)".formatted(call.name(), input));
                }
                request.addUserMessageOfContentBlockParams(results);
                log.append("\n");
            }
            Files.writeString(file, log + "\ninput: " + tokens + " tokens\n");
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: three independent calls
        String question =
            "How many free places are there tonight in yoga, in boxing and in dance?";
        chat("together", question, false);

        // Step 2: the same question, one call at a time
        chat("one-by-one", question, true);

        // Step 3: a call that needs the result of the others
        chat("then-book",
            "Book the class of tonight that has the most free places.", false);
    }
}
