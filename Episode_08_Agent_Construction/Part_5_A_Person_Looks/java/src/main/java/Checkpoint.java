import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.messages.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Checkpoint {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final Map<Integer, Integer> BAGS = Map.of(1, 12, 2, 8, 3, 20);

    record Gym(int room, int places) {
        public String toString() {
            return "boxing, room " + room + ", " + places + " places";
        }
    }

    interface Person { String look(Gym before, Gym after); }

    static Tool tool(String name, String description, String... fields) {
        Map<String, Object> properties = new LinkedHashMap<>();
        for (String field : fields) {
            boolean number = field.equals("room") || field.equals("places");
            properties.put(field, Map.of("type", number ? "integer" : "string"));
        }
        return Tool.builder()
            .name(name)
            .description(description)
            .inputSchema(Tool.InputSchema.builder()
                .properties(JsonValue.from(properties))
                .required(List.of(fields))
                .build())
            .build();
    }

    static final Tool READ = tool("read_class",
        "Read one class: sport, room, places. It changes nothing.", "hour");
    static final Tool UPDATE = tool("update_class", """
        Change the room and the number of places of a class.
        Customers see the change at once. Read the class first. Between 1 and 30 places.
        A person can refuse the change: then read the reason, and propose another one.""",
        "hour", "room", "places");
    static final Tool ASK = tool("ask_person",
        "Ask the team a question, when something is not clear.", "question");
    static final String SYSTEM = """
        You manage the classes of a gym with your tools. Work alone.
        If a result is not what you expect, do not guess.
        At the end, answer in two short sentences, in plain text.""";

    static Gym gym;

    static String run(String tool, Map<?, ?> input, Person person) {
        if (tool.equals("ask_person")) {
            return "Sorry, I wanted to say 18:00. How many places does it have?";
        }
        if (!input.get("hour").equals("18:00")) {
            return "error: no class at " + input.get("hour");
        }
        if (tool.equals("read_class")) return "18:00: " + gym;
        var after = new Gym((Integer) input.get("room"), (Integer) input.get("places"));
        if (after.places() < 1 || after.places() > 30) {
            return "error: between 1 and 30 places";
        }
        String answer = person.look(gym, after);
        if (answer.equals("yes")) {
            gym = after;
            return "written: " + after;
        }
        return "refused, nothing is written: " + answer;
    }

    static void agent(String name, String goal, List<Tool> tools, Person person)
            throws IOException {
        Path file = Path.of("checkpoint-" + name + ".txt");
        if (!Files.exists(file)) {
            gym = new Gym(1, 12);
            var log = new StringBuilder("goal: " + goal + "\n");
            var request = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(SYSTEM)
                .tools(tools.stream().map(ToolUnion::ofTool).toList())
                .addUserMessage(goal);
            for (int turn = 0; turn < 10; turn++) {
                Message answer = client.messages().create(request.build());
                request.addMessage(answer);
                List<ContentBlockParam> results = new ArrayList<>();
                for (ContentBlock block : answer.content()) {
                    if (!block.isToolUse()) continue;
                    ToolUseBlock call = block.asToolUse();
                    Map<?, ?> input = call._input().convert(Map.class);
                    String result = run(call.name(), input, person);
                    log.append("%s%s\n  -> %s\n"
                        .formatted(call.name(), input.values(), result));
                    results.add(ContentBlockParam.ofToolResult(
                        ToolResultBlockParam.builder()
                            .toolUseId(call.id())
                            .content(result)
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

    static String manager(Gym before, Gym after) {
        int bags = BAGS.getOrDefault(after.room(), 0);
        if (after.places() > bags) {
            return "Room %d has only %d boxing bags. Room 3 has 20."
                .formatted(after.room(), bags);
        }
        return "yes";
    }

    public static void main(String[] args) throws IOException {
        // Step 1: nobody looks at the change
        String full = "The boxing class of 18:00 is always full. Give it 20 places.";
        agent("nobody", full, List.of(READ, UPDATE), (before, after) -> "yes");

        // Step 2: a person looks before we write
        agent("manager", full, List.of(READ, UPDATE), Checkpoint::manager);

        // Step 3: a result that the agent did not expect
        agent("ask", "Give 15 places to the class of 19:00.",
            List.of(READ, UPDATE, ASK), Checkpoint::manager);
    }
}
