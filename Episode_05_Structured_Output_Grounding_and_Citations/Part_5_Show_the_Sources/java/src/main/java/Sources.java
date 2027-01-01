import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.errors.BadRequestException;
import com.anthropic.models.messages.*;
import com.fasterxml.jackson.databind.json.JsonMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Sources {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static JsonMapper json = ObjectMappers.jsonMapper();

    static List<ContentBlockParam> pages() throws IOException {
        List<ContentBlockParam> blocks = new ArrayList<>();
        String help = Files.readString(Path.of("help.md"));
        for (String page : help.substring(2).split("\n# ")) {
            String[] parts = page.split("\n", 2);
            blocks.add(ContentBlockParam.ofDocument(DocumentBlockParam.builder()
                .title(parts[0])
                .textSource(parts[1])
                .citations(CitationsConfigParam.builder().enabled(true).build())
                .build()));
        }
        return blocks;
    }

    static MessageCreateParams.Builder request(String question) throws IOException {
        List<ContentBlockParam> blocks = pages();
        blocks.add(ContentBlockParam.ofText(
            TextBlockParam.builder().text(question).build()));
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(4000)
            .system("Answer the customer of a gym with the help pages. Be short.")
            .addUserMessageOfContentBlockParams(blocks);
    }

    static void ask(String name, String question) throws IOException {
        Path file = Path.of(name + ".json");
        if (!Files.exists(file)) {
            Message answer = client.messages().create(request(question).build());
            Files.writeString(file, json.writeValueAsString(answer));
        }
        Message answer = json.readValue(file.toFile(), Message.class);
        StringBuilder text = new StringBuilder();
        List<String> sources = new ArrayList<>();
        for (ContentBlock block : answer.content()) {
            if (block.isText()) {
                text.append(block.asText().text());
                for (var citation : block.asText().citations().orElse(List.of())) {
                    var place = citation.asCharLocation();
                    String title = place.documentTitle().orElse("");
                    sources.add(title + ": " + place.citedText().strip());
                    text.append("[" + sources.size() + "]");
                }
            }
        }
        System.out.println("--- " + name + "\n" + text + "\n");
        for (int i = 0; i < sources.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + sources.get(i));
        }
    }

    record Friend(String price, String age) {}

    public static void main(String[] args) throws IOException {
        // Step 1: an answer with its sources
        ask("friend", "Can I come with a friend, and until when can we cancel?");

        // Step 2: citations and a schema together
        Path file = Path.of("error.txt");
        if (!Files.exists(file)) {
            try {
                client.messages().create(request("What does a friend pay?")
                    .outputConfig(Friend.class).build());
            } catch (BadRequestException e) {
                Files.writeString(file, "error " + e.getMessage());
            }
        }
        System.out.println("\n" + Files.readString(file) + "\n");

        // Step 3: one line for each field, and its source
        ask("fields", """
            Find three values in the pages: friend_price, friend_age, gloves_price.
            Write one line for each one, like this, name: value
            After the colon, write only the value.""");
    }
}
