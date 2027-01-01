import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.core.ObjectMappers;
import com.anthropic.errors.BadRequestException;
import com.anthropic.models.messages.ContentBlockParam;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Tool;
import com.anthropic.models.messages.ToolResultBlockParam;
import com.anthropic.models.messages.ToolUseBlock;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Loop {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final Map<String, String> CLASSES = Map.of(
        "monday", "yoga at 6 pm, boxing at 7 pm",
        "tuesday", "dance at 6 pm, yoga at 8 pm");
    static final Tool TOOL = Tool.builder()
        .name("get_classes")
        .description("Get the classes of the gym for one day, with their hours.")
        .inputSchema(Tool.InputSchema.builder()
            .properties(JsonValue.from(Map.of("day",
                Map.of("type", "string", "description", "In small letters: monday"))))
            .addRequired("day")
            .build())
        .build();

    static MessageCreateParams.Builder request() {
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(4000)
            .addTool(TOOL)
            .addUserMessage("Which classes do you have on Tuesday?");
    }

    static Message ask(String name, MessageCreateParams.Builder request)
            throws IOException {
        Path file = Path.of(name + ".json");
        if (!Files.exists(file)) {
            Message answer = client.messages().create(request.build());
            Files.writeString(file, ObjectMappers.jsonMapper().writeValueAsString(answer));
        }
        Message answer = ObjectMappers.jsonMapper()
            .readValue(Files.readString(file), Message.class);
        System.out.println("--- " + name + ", stop reason: " + answer.stopReason().get());
        answer.content().forEach(block -> {
            block.text().ifPresent(part -> System.out.println("text: " + part.text()));
            block.toolUse().ifPresent(use -> System.out.println(
                "tool: " + use.name() + " " + use._input() + "\nid: " + use.id()));
        });
        System.out.println();
        return answer;
    }

    public static void main(String[] args) throws IOException {
        // Step 1: Claude asks for a tool
        Message asked = ask("question", request());

        // Step 2: our code runs the tool, and sends the result
        ToolUseBlock call = asked.content().stream()
            .flatMap(block -> block.toolUse().stream()).findFirst().get();
        Map<?, ?> input = call._input().convert(Map.class);
        ToolResultBlockParam result = ToolResultBlockParam.builder()
            .toolUseId(call.id())
            .content(CLASSES.get(input.get("day")))
            .build();
        ask("answer", request().addMessage(asked).addUserMessageOfContentBlockParams(
            List.of(ContentBlockParam.ofToolResult(result))));

        // Step 3: we forget the result
        Path file = Path.of("forgotten.txt");
        if (!Files.exists(file)) {
            try {
                ask("forgotten", request().addMessage(asked).addUserMessage("So?"));
            } catch (BadRequestException error) {
                Files.writeString(file, "error " + error.getMessage());
            }
        }
        System.out.println("--- forgotten\n" + Files.readString(file));
    }
}
