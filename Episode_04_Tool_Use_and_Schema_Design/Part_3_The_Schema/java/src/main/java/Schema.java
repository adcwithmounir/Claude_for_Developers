import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Tool;
import com.anthropic.models.messages.ToolUseBlock;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

public class Schema {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final List<String> CLASSES = List.of("YOGA", "BOXING", "DANCE");
    static final List<String> COACHES = List.of("Mia", "Tom", "Lina");
    static final List<String> MESSAGES = List.of(
        "Book yoga on Friday, for my wife and me.",
        "I want to box tomorrow.",
        "One place for dance on Thursday, with Tom.");
    static final String SYSTEM = """
        You book classes for the customers of a gym. Today is Monday, January 4, 2027.
        Always book directly with the tool. Never ask a question.""";

    static String check(Map<?, ?> booking) {
        try {
            LocalDate.parse(booking.get("date").toString());
        } catch (DateTimeParseException e) {
            return "WRONG DATE";
        }
        if (!CLASSES.contains(booking.get("class"))) return "WRONG CLASS";
        if (!(booking.get("places") instanceof Integer)) return "PLACES IS A TEXT";
        Object coach = booking.get("coach");
        if (coach != null && !COACHES.contains(coach)) return "UNKNOWN COACH";
        return "ok";
    }

    static void test(String name, Map<String, ?> fields, List<String> required,
                     boolean strict) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            Tool tool = Tool.builder()
                .name("book_class")
                .description("Book a class at the gym for the customer.")
                .strict(strict)
                .inputSchema(Tool.InputSchema.builder()
                    .properties(JsonValue.from(fields))
                    .required(required)
                    .putAdditionalProperty("additionalProperties", JsonValue.from(false))
                    .build())
                .build();
            StringBuilder result = new StringBuilder("--- " + name + "\n");
            for (String message : MESSAGES) {
                Message answer = client.messages().create(MessageCreateParams.builder()
                    .model("claude-haiku-5-5")
                    .maxTokens(4000)
                    .system(SYSTEM)
                    .addTool(tool)
                    .addUserMessage(message)
                    .build());
                List<ToolUseBlock> calls = answer.content().stream()
                    .flatMap(block -> block.toolUse().stream()).toList();
                for (ToolUseBlock call : calls) {
                    Map<?, ?> booking = call._input().convert(Map.class);
                    String json = ObjectMappers.jsonMapper().writeValueAsString(booking);
                    result.append("[%s] %s\n".formatted(check(booking), json));
                }
            }
            Files.writeString(file, result);
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: four texts, all required
        Map<String, ?> text = Map.of("type", "string");
        test("loose", Map.of("class", text, "date", text, "places", text, "coach", text),
            List.of("class", "date", "places", "coach"), false);

        // Step 2: exact types, closed list, strict
        Map<String, ?> course = Map.of("type", "string", "enum", CLASSES);
        Map<String, ?> date = Map.of("type", "string", "format", "date");
        Map<String, ?> places = Map.of(
            "type", "integer", "description", "Number of persons");
        Map<String, ?> coach = Map.of(
            "type", "string", "description", "First name of the coach");
        test("exact",
            Map.of("class", course, "date", date, "places", places, "coach", coach),
            List.of("class", "date", "places", "coach"), true);

        // Step 3: the coach is optional
        coach = Map.of("type", "string",
            "description", "Only if the customer gives the name of a coach");
        test("optional",
            Map.of("class", course, "date", date, "places", places, "coach", coach),
            List.of("class", "date", "places"), true);
    }
}
