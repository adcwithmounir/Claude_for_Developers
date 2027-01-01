import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Search {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String CARD = "How much is a card of ten classes?";
    static final String BUGGY = "Where can I put my buggy during the class?";

    static List<String> allPages() throws IOException {
        String help = Files.readString(Path.of("help.md"));
        return List.of(help.substring(2).split("\n# "));
    }

    static String ask(String name, String question, List<String> pages)
            throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            String text = "<pages>\n# " + String.join("\n# ", pages) + "</pages>\n\n";
            Message answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(text + """
                    Answer the customer of a gym in one short sentence.
                    Use only the pages.
                    If the answer isn't there, write only: NOT FOUND""")
                .addUserMessage(question)
                .build());
            StringBuilder found = new StringBuilder();
            answer.content().forEach(block ->
                block.text().ifPresent(part -> found.append(part.text())));
            Files.writeString(file, "%s: %d pages, %d input tokens\n%s\n".formatted(
                name, pages.size(), answer.usage().inputTokens(), found));
        }
        System.out.println(Files.readString(file));
        return Files.readString(file);
    }

    static long score(String page, String question) {
        return Stream.of(question.toLowerCase().split("\\W+"))
            .filter(word -> word.length() > 3)
            .filter(word -> page.toLowerCase().contains(word))
            .count();
    }

    static List<String> search(String question) throws IOException {
        List<String> best = allPages().stream()
            .sorted(Comparator.comparing((String page) -> -score(page, question)))
            .limit(2)
            .toList();
        for (String page : best) {
            String title = page.lines().findFirst().orElse("");
            System.out.println("selected: " + title + ", " + score(page, question));
        }
        return best;
    }

    public static void main(String[] args) throws IOException {
        // Step 1: all the pages
        ask("card-all", CARD, allPages());

        // Step 2: only the two best pages
        ask("card-search", CARD, search(CARD));
        String answer = ask("buggy-search", BUGGY, search(BUGGY));

        // Step 3: not found? then all the pages
        if (answer.contains("NOT FOUND")) {
            ask("buggy-all", BUGGY, allPages());
        }
    }
}
