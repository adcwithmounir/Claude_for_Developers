import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.messages.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Limits {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static Tool tool(String name, String description, String field, String kind) {
        return Tool.builder()
            .name(name)
            .description(description)
            .inputSchema(Tool.InputSchema.builder()
                .properties(JsonValue.from(Map.of(field, Map.of("type", kind))))
                .addRequired(field)
                .build())
            .build();
    }

    static final Tool READ =
        tool("read_page", "Read one page of customer messages.", "page", "integer");
    static final Tool CHECK =
        tool("check_payment", "The state of a payment.", "payment", "string");
    static final String SYSTEM = """
        You work alone for a gym, and nobody reads you before the end.
        Continue until you have the final answer. Call one tool at a time.""";

    static String run(ToolUseBlock call) {
        if (call.name().equals("read_page")) {
            Map<?, ?> input = call._input().convert(Map.class);
            int page = (Integer) input.get("page");
            return "page %d: 2 messages about the showers. Next page: %d"
                .formatted(page, page + 1);
        }
        return "in progress, please check again";
    }

    static void agent(String name, String goal, int turns, int budget)
            throws IOException {
        Path file = Path.of("limits-" + name + ".txt");
        if (!Files.exists(file)) {
            var log = new StringBuilder("goal: " + goal + "\n");
            long tokens = 0;
            List<String> seen = new ArrayList<>();
            String end = "STOPPED, " + turns + " turns";
            var request = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(SYSTEM)
                .addTool(READ)
                .addTool(CHECK)
                .addUserMessage(goal);
            for (int turn = 1; turn <= turns; turn++) {
                Message answer = client.messages().create(request.build());
                tokens += answer.usage().inputTokens() + answer.usage().outputTokens();
                request.addMessage(answer);
                String asked = "";
                List<ContentBlockParam> results = new ArrayList<>();
                for (ContentBlock block : answer.content()) {
                    if (!block.isToolUse()) continue;
                    ToolUseBlock call = block.asToolUse();
                    asked += " " + call.name() + " " + call._input();
                    results.add(ContentBlockParam.ofToolResult(
                        ToolResultBlockParam.builder()
                            .toolUseId(call.id())
                            .content(run(call))
                            .build()));
                }
                if (results.isEmpty()) {
                    answer.content().forEach(block ->
                        block.text().ifPresent(part -> log.append(part.text())));
                    end = "\nfinished";
                    break;
                }
                log.append("turn " + turn + ":" + asked + "\n");
                if (tokens > budget) {
                    end = "STOPPED, more than " + budget + " tokens";
                    break;
                }
                seen.add(asked);
                if (Collections.frequency(seen, asked) == 3) {
                    end = "STOPPED, three times the same call";
                    break;
                }
                request.addUserMessageOfContentBlockParams(results);
            }
            Files.writeString(file, log + end + ", " + tokens + " tokens in all\n");
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: a maximum number of turns
        String read = "Read all the messages. How many talk about the showers?";
        agent("turns", read, 5, 100_000);

        // Step 2: a budget of tokens
        agent("budget", read, 30, 5_000);

        // Step 3: always the same call
        agent("same", "Tell me when the payment P-85 is finished.", 30, 100_000);
    }
}
