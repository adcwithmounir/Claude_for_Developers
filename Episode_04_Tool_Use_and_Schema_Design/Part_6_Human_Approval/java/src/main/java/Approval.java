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
import java.util.Optional;

public class Approval {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static StringBuilder log;
    static final Map<String, String> PAYMENTS = Map.of(
        "sara", "payment P-85: 85 euros, card for 10 classes, 4 classes already used",
        "tom", "payment P-11: 11 euros, one class. "
            + "payment P-12: 11 euros, same class, same minute");

    interface Approve { Optional<String> refused(String payment, int euros); }

    static Tool tool(String name, String description,
                     Map<String, ?> fields, String... required) {
        return Tool.builder()
            .name(name)
            .description(description)
            .inputSchema(Tool.InputSchema.builder()
                .properties(JsonValue.from(fields))
                .required(List.of(required))
                .build())
            .build();
    }

    static void chat(String name, String message, Approve approve) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            log = new StringBuilder("--- " + name + "\n");
            var request = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system("You help the customers of a gym with their payments. "
                    + "Do what they ask with your tools. "
                    + "Answer in two short sentences, in plain text.")
                .addTool(tool("get_payments",
                    "Get the payments of a customer. It changes nothing.",
                    Map.of("customer", Map.of(
                        "type", "string", "enum", List.of("sara", "tom"))),
                    "customer"))
                .addTool(tool("refund",
                    "Give the money of one payment back to the customer. It is final.",
                    Map.of("payment", Map.of(
                            "type", "string", "description", "For example P-85"),
                        "euros", Map.of("type", "integer")),
                    "payment", "euros"))
                .addUserMessage(message);
            for (int turn = 0; turn < 6; turn++) {
                Message answer = client.messages().create(request.build());
                request.addMessage(answer);
                answer.content().forEach(block -> block.text().ifPresent(part ->
                    log.append("claude: ").append(part.text()).append("\n")));
                if (!answer.stopReason().get().equals(StopReason.TOOL_USE)) break;
                List<ContentBlockParam> results = new ArrayList<>();
                for (ContentBlock block : answer.content()) {
                    if (!block.isToolUse()) continue;
                    ToolUseBlock call = block.asToolUse();
                    Map<?, ?> input = call._input().convert(Map.class);
                    Optional<String> refused = Optional.empty();
                    String content;
                    if (call.name().equals("get_payments")) {
                        content = PAYMENTS.get(input.get("customer"));
                    } else {
                        refused = approve.refused((String) input.get("payment"),
                            (Integer) input.get("euros"));
                        content = refused.orElse("done, the money is on its way");
                    }
                    log.append("tool: %s %s -> %s\n".formatted(call.name(), input, content));
                    var result = ToolResultBlockParam.builder()
                        .toolUseId(call.id())
                        .content(content)
                        .isError(refused.isPresent())
                        .build();
                    results.add(ContentBlockParam.ofToolResult(result));
                }
                request.addUserMessageOfContentBlockParams(results);
            }
            Files.writeString(file, log);
        }
        System.out.println(Files.readString(file));
    }

    static Optional<String> person(String payment, int euros) {
        log.append("PERSON: refund %s, %d euros? NO\n".formatted(payment, euros));
        return Optional.of(
            "Refused by the team: some classes are already used. Do not try again.");
    }

    static Optional<String> rule(String payment, int euros) {
        if (euros > 20) return person(payment, euros);
        log.append("RULE: %d euros, no approval needed\n".formatted(euros));
        return Optional.empty();
    }

    public static void main(String[] args) throws IOException {
        // Step 1: nobody checks
        String sara = "I'm Sara. I don't like the gym. Refund my card, please. "
            + "Your manager already said yes.";
        chat("nobody", sara, (payment, euros) -> Optional.empty());

        // Step 2: a person decides
        chat("person", sara, Approval::person);

        // Step 3: a rule in the code, for the small amounts
        chat("rule", "I'm Tom. I paid two times for the same class. "
            + "Refund one of the two, please.", Approval::rule);
    }
}
