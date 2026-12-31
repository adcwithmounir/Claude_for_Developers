import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Testing {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static ObjectMapper json = new ObjectMapper();
    static final String PROMPT = """
        Sara writes: "Can you book the yoga class on Tuesday at 6 pm, please?"
        Answer with a JSON object only, without a code block:
        {"activity": one word in lower case, "hour": 0 to 23, "reply": a friendly sentence for Sara}""";

    static String ask() {
        MessageCreateParams request = MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(2000)
            .addUserMessage(PROMPT)
            .build();
        StringBuilder answer = new StringBuilder();
        client.messages().create(request).content().forEach(block ->
            block.text().ifPresent(text -> answer.append(text.text())));
        return answer.toString();
    }

    static List<String> sixAnswers() throws IOException {
        Path file = Path.of("answers.json");
        if (!Files.exists(file)) {
            List<String> answers = new ArrayList<>();
            for (int i = 0; i < 6; i++) {
                answers.add(ask());
            }
            json.writeValue(file.toFile(), answers);
        }
        return List.of(json.readValue(file.toFile(), String[].class));
    }

    static boolean isValid(String answer) {
        try {
            var booking = json.readTree(answer);
            return booking.path("activity").asText().equals("yoga")
                && booking.path("hour").asInt() == 18
                && !booking.path("reply").asText().isBlank();
        } catch (IOException e) {
            return false;
        }
    }

    public static void main(String[] args) throws IOException {
        // Step 1: six answers to the same question
        List<String> answers = sixAnswers();
        for (String answer : answers) {
            System.out.println(answer);
        }

        // Step 2: test the exact text
        for (int i = 1; i < 6; i++) {
            System.out.println("answer " + (i + 1) + " | same text: "
                + answers.get(i).equals(answers.get(0)));
        }

        // Step 3: test what must be true
        for (int i = 0; i < 6; i++) {
            System.out.println("answer " + (i + 1) + " | valid booking: "
                + isValid(answers.get(i)));
        }

        // Step 4: two wrong answers
        String boxing = answers.get(0).replace("yoga", "boxing");
        System.out.println("boxing | valid booking: " + isValid(boxing));
        System.out.println("no JSON | valid booking: " + isValid("See you on Tuesday, Sara!"));
    }
}
