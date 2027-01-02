import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.messages.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Agent {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static String find(String kind, String word) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("gym.md"));
        lines.removeIf(line -> !line.startsWith(kind) || !line.contains(word));
        return lines.isEmpty() ? "nothing found" : String.join("\n", lines);
    }

    static Tool tool(String name, String description, String field) {
        return Tool.builder()
            .name(name)
            .description(description)
            .inputSchema(Tool.InputSchema.builder()
                .properties(JsonValue.from(Map.of(field, Map.of("type", "string"))))
                .addRequired(field)
                .build())
            .build();
    }

    static final Tool CLASSES = tool("get_classes",
        "The classes of one coach today: hour and sport.", "coach");
    static final Tool COACHES = tool("find_coaches",
        "All the coaches who can teach one sport.", "sport");
    static final String SYSTEM = """
        You plan the classes of a gym. Use your tools, and never guess.
        A coach can teach only one class at the same hour.
        At the end, write one short line for each class, in plain text.""";

    static void agent(String name, String goal) throws IOException {
        Path file = Path.of("agent-" + name + ".txt");
        if (!Files.exists(file)) {
            var log = new StringBuilder("goal: " + goal + "\n");
            var request = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(SYSTEM)
                .addTool(CLASSES)
                .addTool(COACHES)
                .addUserMessage(goal);
            for (int turn = 1; turn <= 10; turn++) {
                Message answer = client.messages().create(request.build());
                request.addMessage(answer);
                List<ContentBlockParam> results = new ArrayList<>();
                for (ContentBlock block : answer.content()) {
                    if (!block.isToolUse()) continue;
                    ToolUseBlock call = block.asToolUse();
                    Map<?, ?> input = call._input().convert(Map.class);
                    String value = (String) input.values().iterator().next();
                    log.append("turn %d: %s(%s)\n".formatted(turn, call.name(), value));
                    String kind = call.name().equals("get_classes") ? "class" : "coach";
                    results.add(ContentBlockParam.ofToolResult(
                        ToolResultBlockParam.builder()
                            .toolUseId(call.id())
                            .content(find(kind, value))
                            .build()));
                }
                if (results.isEmpty()) {
                    answer.content().forEach(block ->
                        block.text().ifPresent(part -> log.append(part.text())));
                    break;
                }
                request.addUserMessageOfContentBlockParams(results);
            }
            Files.writeString(file, log + "\n");
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: our tools, without Claude
        System.out.println(find("class", "Leo"));
        System.out.println(find("coach", "boxing"));
        System.out.println();

        // Step 2: the agent receives a goal
        agent("sick", "Leo is sick today. Who can take his classes?");

        // Step 3: the same agent, another goal
        agent("nora", "Nora wants to leave before 18:00. Is it possible?");
    }
}
