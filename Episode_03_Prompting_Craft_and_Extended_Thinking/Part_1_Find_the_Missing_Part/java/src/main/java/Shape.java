import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Shape {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final List<String> MESSAGES = List.of(
        "I paid twice in May! Please fix this today.",
        "Hi, can I move my yoga class from Monday to Friday?",
        "The shower on the first floor is cold. No hurry.");
    static final List<String> TEAMS = List.of("PAYMENT", "BOOKING", "BUILDING");

    static String check(String text) {
        try {
            var ticket = new ObjectMapper().readTree(text);
            boolean ok = TEAMS.contains(ticket.path("category").asText());
            return ok ? "ok" : "WRONG CATEGORY";
        } catch (JsonProcessingException e) {
            return "NOT JSON";
        }
    }

    static void test(String name, String instruction) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder result = new StringBuilder("--- " + name + "\n");
            for (String message : MESSAGES) {
                Message answer = client.messages().create(MessageCreateParams.builder()
                    .model("claude-haiku-5-5")
                    .maxTokens(4000)
                    .addUserMessage(instruction + "\n\n" + message)
                    .build());
                StringBuilder text = new StringBuilder();
                answer.content().forEach(block ->
                    block.text().ifPresent(part -> text.append(part.text())));
                String line = text.toString().strip().replaceAll("\\s+", " ");
                String start = line.substring(0, Math.min(150, line.length()));
                result.append("[%s] %s\n".formatted(check(text.toString()), start));
            }
            Files.writeString(file, result);
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: a vague instruction
        test("vague", "Extract the key information from this message.");

        // Step 2: the names of the fields
        test("fields", "Extract the category, the urgency and a short summary, as JSON.");

        // Step 3: a complete output constraint
        test("constraint", """
            Extract three fields from this message, as JSON:
            "category": PAYMENT, BOOKING or BUILDING
            "urgency": LOW or HIGH
            "summary": one sentence, ten words at most
            Answer with the JSON object only: no code block, no other text.""");
    }
}
