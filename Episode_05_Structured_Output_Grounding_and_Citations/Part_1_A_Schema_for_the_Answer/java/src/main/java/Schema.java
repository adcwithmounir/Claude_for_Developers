import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.JsonValue;
import com.anthropic.models.messages.JsonOutputFormat;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.OutputConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Schema {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static ObjectMapper json = new ObjectMapper();
    static final List<String> MESSAGES = List.of(
        "Hi, it's Sara. I'd like two places for yoga on Monday.",
        "Please cancel my boxing class tomorrow. Thanks, Tom",
        "Can I do dance on Friday instead of Thursday?");
    static final List<String> ACTIONS = List.of("BOOK", "CANCEL", "MOVE");

    static final String TEXT = "{\"type\": \"string\"}";
    static final String ACTION = """
        {"type": "string", "enum": ["BOOK", "CANCEL", "MOVE"]}""";
    static final String TEXT_OR_NULL = """
        {"type": ["string", "null"]}""";

    static String schema(String name, String action) {
        return """
            {
              "type": "object",
              "properties": {
                "name": %s,
                "action": %s,
                "sport": {"type": "string"}
              },
              "required": ["name", "action", "sport"],
              "additionalProperties": false
            }""".formatted(name, action);
    }

    static OutputConfig output(String schema) throws IOException {
        var builder = JsonOutputFormat.Schema.builder();
        json.readTree(schema).properties().forEach(field ->
            builder.putAdditionalProperty(
                field.getKey(), JsonValue.fromJsonNode(field.getValue())));
        return OutputConfig.builder()
            .format(JsonOutputFormat.builder().schema(builder.build()).build())
            .build();
    }

    static void test(String name, String schema) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder result = new StringBuilder("--- " + name + "\n");
            for (String message : MESSAGES) {
                Message answer = client.messages().create(MessageCreateParams.builder()
                    .model("claude-haiku-5-5")
                    .maxTokens(4000)
                    .addUserMessage("Read this message of a customer.\n\n" + message)
                    .outputConfig(output(schema))
                    .build());
                StringBuilder text = new StringBuilder();
                answer.content().forEach(block ->
                    block.text().ifPresent(part -> text.append(part.text())));
                JsonNode order = json.readTree(text.toString());
                boolean ok = ACTIONS.contains(order.get("action").asText());
                result.append("[%s] %s\n".formatted(ok ? "ok" : "WRONG ACTION", order));
            }
            Files.writeString(file, result);
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: three fields, and each one is a text
        test("text", schema(TEXT, TEXT));

        // Step 2: a closed list of actions
        test("enum", schema(TEXT, ACTION));

        // Step 3: the name can be missing
        test("null", schema(TEXT_OR_NULL, ACTION));
    }
}
