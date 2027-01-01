import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Tool;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Choice {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    record Question(String text, int expected) {}
    static final List<Question> QUESTIONS = List.of(
        new Question("Is there a yoga class tonight?", 0),
        new Question("Who teaches boxing on Friday?", 0),
        new Question("What do I need to bring to a dance class?", 1),
        new Question("How long is a yoga class?", 1),
        new Question("How much is a card for ten classes?", -1));

    static Tool tool(String name, String description) {
        return Tool.builder()
            .name(name)
            .description(description)
            .inputSchema(Tool.InputSchema.builder()
                .properties(JsonValue.from(
                    Map.of("class_name", Map.of("type", "string"))))
                .build())
            .build();
    }

    static void test(String name, Tool first, Tool second) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder result = new StringBuilder("--- " + name + "\n");
            int good = 0;
            for (Question question : QUESTIONS) {
                Message answer = client.messages().create(MessageCreateParams.builder()
                    .model("claude-haiku-5-5")
                    .maxTokens(4000)
                    .addTool(first)
                    .addTool(second)
                    .addUserMessage(question.text())
                    .build());
                List<String> used = answer.content().stream()
                    .flatMap(block -> block.toolUse().stream())
                    .map(use -> use.name()).toList();
                List<String> correct = switch (question.expected()) {
                    case 0 -> List.of(first.name());
                    case 1 -> List.of(second.name());
                    default -> List.of();
                };
                boolean ok = used.equals(correct);
                if (ok) good++;
                String names = used.isEmpty() ? "no tool" : String.join(" + ", used);
                result.append("%s %s -> %s\n".formatted(
                    ok ? "ok   " : "WRONG", question.text(), names));
            }
            result.append("%d of %d\n".formatted(good, QUESTIONS.size()));
            Files.writeString(file, result);
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: two names and two descriptions that say nothing
        String vague = "Use this to find information about the classes.";
        test("vague", tool("get_data", vague), tool("get_info", vague));

        // Step 2: better names, the same descriptions
        test("names", tool("get_timetable", vague), tool("get_catalog", vague));

        // Step 3: descriptions that say when, and when not
        test("descriptions", tool("get_timetable", """
            Get the classes of this week: day, hour, coach and free places.
            Use it to know when a class is, who teaches it, or if there is a place.
            Do not use it to explain what a class is. It does not know the prices."""),
            tool("get_catalog", """
            Get the description of a type of class: level, length and equipment.
            Use it to know what a class is, how long it is, or what to bring.
            Do not use it for a day, an hour or a coach. It does not know the prices."""));
    }
}
