import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.StopReason;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Checks {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static JsonMapper json = ObjectMappers.jsonMapper();

    enum Kind { BOOKING, OTHER }
    enum Sport { YOGA, BOXING, DANCE }
    enum Day { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }
    record Request(Kind kind, Sport sport, Day day, int places) {}

    static final List<String> MESSAGES = List.of(
        "Two places for yoga on Monday, please.",
        "Twelve places for yoga on Monday, for my company.",
        "One place for boxing on Sunday, please.",
        "Is there a car park next to the gym?");
    static final Map<Sport, List<Day>> TIMETABLE = Map.of(
        Sport.YOGA, List.of(Day.MONDAY, Day.THURSDAY),
        Sport.BOXING, List.of(Day.TUESDAY, Day.FRIDAY),
        Sport.DANCE, List.of(Day.WEDNESDAY));

    static Message ask(int number, int limit) throws IOException {
        Path file = Path.of("message-" + number + "-limit-" + limit + ".json");
        if (!Files.exists(file)) {
            var params = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(limit)
                .system("Read the message of a customer of a gym.")
                .addUserMessage(MESSAGES.get(number - 1))
                .outputConfig(Request.class)
                .build();
            Message answer = client.messages().create(params.rawParams());
            Files.writeString(file, json.writeValueAsString(answer));
        }
        return json.readValue(file.toFile(), Message.class);
    }

    static String text(Message answer) {
        StringBuilder text = new StringBuilder();
        answer.content().forEach(block ->
            block.text().ifPresent(part -> text.append(part.text())));
        return text.toString();
    }

    static String problem(Request request) {
        if (request.kind() == Kind.OTHER) {
            return "not a booking";
        }
        if (request.places() < 1 || request.places() > 4) {
            return "1 to 4 places only";
        }
        if (!TIMETABLE.get(request.sport()).contains(request.day())) {
            return "no class on this day";
        }
        return "";
    }

    static String handle(int number) throws IOException {
        for (int limit : List.of(10, 4000)) {
            Message answer = ask(number, limit);
            if (answer.stopReason().orElseThrow().equals(StopReason.END_TURN)) {
                try {
                    Request request = json.readValue(text(answer), Request.class);
                    String problem = problem(request);
                    return problem.isEmpty() ? "BOOKED" : "HUMAN: " + problem;
                } catch (JsonProcessingException e) {
                    System.out.println("not the JSON that we expect");
                }
            }
        }
        return "HUMAN: no complete answer";
    }

    static void show(int number, int limit) throws IOException {
        Message answer = ask(number, limit);
        System.out.println("limit: " + limit);
        System.out.println("stop reason: " + answer.stopReason().orElseThrow());
        System.out.println("text: " + text(answer) + "\n");
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the same message, with two limits
        show(1, 10);
        show(1, 4000);

        // Step 2: a perfect JSON, and our own rules
        for (int number = 1; number <= 4; number++) {
            String text = text(ask(number, 4000));
            String problem = problem(json.readValue(text, Request.class));
            System.out.println(text + "\n  -> " + (problem.isEmpty() ? "ok" : problem));
        }

        // Step 3: one method that never breaks
        System.out.println();
        for (int number = 1; number <= 4; number++) {
            System.out.println(handle(number) + " | " + MESSAGES.get(number - 1));
        }
    }
}
