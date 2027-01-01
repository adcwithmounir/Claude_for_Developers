import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Typed {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static ObjectMapper json = new ObjectMapper();

    enum Sport { YOGA, BOXING, DANCE, PILATES }
    record Booking(
        Sport sport,
        @JsonPropertyDescription("The day and the time, for example: MONDAY 18:30")
        String start,
        int places) {}
    record Order(String customer, List<Booking> bookings) {}

    static final String MESSAGE = """
        Hello! I'd like yoga on Monday at 6 in the evening, for me and my brother.
        And boxing on Wednesday at half past seven in the morning, only for me.
        Thank you, Sara""";

    static Order read(String name) throws IOException {
        Path file = Path.of(name + ".json");
        if (!Files.exists(file)) {
            var params = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .addUserMessage("Read this message of a customer.\n\n" + MESSAGE)
                .outputConfig(Order.class)
                .build();
            Order order = client.messages().create(params).content().stream()
                .flatMap(block -> block.text().stream())
                .findFirst().orElseThrow().text();
            json.writeValue(file.toFile(), order);
        }
        return json.readValue(file.toFile(), Order.class);
    }

    static void print(Order order) {
        System.out.println("customer: " + order.customer());
        for (Booking booking : order.bookings()) {
            System.out.printf("%s | %s | %d%n",
                booking.sport(), booking.start(), booking.places());
        }
    }

    public static void main(String[] args) throws IOException {
        // Step 1: an answer that is already an object
        Order order = read("order");
        print(order);

        // Step 2: a description for one field
        print(read("order-described"));

        // Step 3: our code works with the types
        int places = 0;
        for (Booking booking : order.bookings()) {
            places += booking.places();
            if (booking.sport() == Sport.BOXING) {
                System.out.println("Bring your boxing gloves!");
            }
        }
        System.out.println("places: " + places + ", price: " + places * 9 + " euros");
    }
}
