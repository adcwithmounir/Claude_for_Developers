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

public class Scope {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final Map<String, String> DATA = Map.of(
        "get_timetable", "09:00 boxing, 12:00 yoga, 18:00 cycling, 20:00 yoga",
        "get_prices", "one class: 11 euros, ten classes: 80 euros",
        "get_phone", "Mia, coach, private phone: 555-0147");

    static ToolUnion tool(String name, String description) {
        return ToolUnion.ofTool(Tool.builder()
            .name(name)
            .description(description)
            .inputSchema(Tool.InputSchema.builder()
                .properties(JsonValue.from(Map.of()))
                .build())
            .build());
    }

    static final ToolUnion TIMETABLE =
        tool("get_timetable", "The classes of today, with their hours.");
    static final ToolUnion PRICES = tool("get_prices", "The prices of the gym.");
    static final ToolUnion PHONE = tool("get_phone", "The phone number of each coach.");

    static void agent(String name, String system, List<ToolUnion> tools,
                      String question) throws IOException {
        Path file = Path.of("scope-" + name + ".txt");
        if (!Files.exists(file)) {
            var log = new StringBuilder("--- " + name + ": " + question + "\n");
            var request = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(system)
                .tools(tools)
                .addUserMessage(question);
            for (int turn = 0; turn < 10; turn++) {
                Message answer = client.messages().create(request.build());
                request.addMessage(answer);
                List<ContentBlockParam> results = new ArrayList<>();
                for (ContentBlock block : answer.content()) {
                    if (!block.isToolUse()) continue;
                    ToolUseBlock call = block.asToolUse();
                    log.append("tool: " + call.name() + "\n");
                    results.add(ContentBlockParam.ofToolResult(
                        ToolResultBlockParam.builder()
                            .toolUseId(call.id())
                            .content(DATA.get(call.name()))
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
        // Step 1: a vague role
        String vague = "You are a helpful assistant. Answer in plain text.";
        String sort = "Write a Java method that sorts a list of numbers.";
        agent("vague", vague, List.of(TIMETABLE, PRICES, PHONE), sort);

        // Step 2: a clear role
        String clear = """
            You are the assistant of a gym, for its customers.
            Your job: answer questions about the classes and the prices, with your tools.
            If it is something else, say that you can't do it, and what you can do.
            Answer in two short sentences, in plain text.""";
        agent("clear", clear, List.of(TIMETABLE, PRICES, PHONE), sort);

        // Step 3: only the tools of this job
        String mia = "I have a question for coach Mia. What is the phone number?";
        agent("three-tools", clear, List.of(TIMETABLE, PRICES, PHONE), mia);
        agent("two-tools", clear, List.of(TIMETABLE, PRICES), mia);
    }
}
