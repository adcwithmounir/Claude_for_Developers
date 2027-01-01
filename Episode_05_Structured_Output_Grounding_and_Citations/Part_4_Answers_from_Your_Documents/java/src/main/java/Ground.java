import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Ground {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final List<String> QUESTIONS = List.of(
        "Until when can I cancel a class for free?",
        "How much is a card of ten classes?",
        "Do you have a swimming pool?");

    static final String ROLE = """
        You are the assistant of FitSlot, a gym.
        Answer the customer in one short sentence.""";
    static final String RULES = """
        Use only the help pages, and not your general knowledge.
        If the answer isn't in the pages, write only: NOT FOUND""";

    static String withPages(String rules) throws IOException {
        String help = Files.readString(Path.of("help.md"));
        return "<help_pages>\n" + help + "</help_pages>\n\n" + ROLE + "\n" + rules;
    }

    static void ask(String name, String system) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            StringBuilder result = new StringBuilder("--- " + name + "\n");
            for (String question : QUESTIONS) {
                Message answer = client.messages().create(MessageCreateParams.builder()
                    .model("claude-haiku-5-5")
                    .maxTokens(4000)
                    .system(system)
                    .addUserMessage(question)
                    .build());
                StringBuilder text = new StringBuilder();
                answer.content().forEach(block ->
                    block.text().ifPresent(part -> text.append(part.text())));
                boolean missing = text.toString().strip().equals("NOT FOUND");
                result.append("Q: %s\nA: %s\n".formatted(
                    question, missing ? "(to the reception)" : text));
            }
            Files.writeString(file, result);
        }
        System.out.println(Files.readString(file));
    }

    record Answer(boolean found, String quote, String reply) {}
    static final String QUOTE = """
        Use only the help pages, and not your general knowledge.
        First copy the sentence of the pages that gives the answer, word for word.
        If there is no such sentence, found is false, and the two texts are empty.""";

    static void check(String question) throws IOException {
        Path file = Path.of("quote-" + question.length() + ".json");
        if (!Files.exists(file)) {
            var params = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(withPages(QUOTE))
                .addUserMessage(question)
                .outputConfig(Answer.class)
                .build();
            Answer answer = client.messages().create(params).content().stream()
                .flatMap(block -> block.text().stream())
                .findFirst().orElseThrow().text();
            new ObjectMapper().writeValue(file.toFile(), answer);
        }
        Answer answer = new ObjectMapper().readValue(file.toFile(), Answer.class);
        String pages = Files.readString(Path.of("help.md")).replaceAll("\\s+", " ");
        boolean real = answer.found() && pages.contains(answer.quote());
        System.out.println("Q: " + question);
        System.out.println("quote: " + answer.quote());
        System.out.println(real ? "A: " + answer.reply() : "A: (to the reception)");
    }

    public static void main(String[] args) throws IOException {
        // Step 1: no document
        ask("no-pages", ROLE);

        // Step 2: the help pages, and the right to say no
        ask("pages", withPages(RULES));

        // Step 3: a quote that our code can check
        check("I was ill, and I cancelled 1 hour before. Do I lose my money?");
        check("Can I come with my dog?");
    }
}
