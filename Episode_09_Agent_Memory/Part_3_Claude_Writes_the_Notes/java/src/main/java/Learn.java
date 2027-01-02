import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Learn {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static String ask(String name, String system, String message) throws IOException {
        Path file = Path.of("learn-" + name + ".txt");
        if (!Files.exists(file)) {
            var answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system(system)
                .addUserMessage(message)
                .build());
            var text = new StringBuilder();
            answer.content().forEach(block ->
                block.text().ifPresent(part -> text.append(part.text())));
            Files.writeString(file, text);
        }
        return Files.readString(file);
    }

    static String update(int number, String notes, String visit) throws IOException {
        String system = """
            You keep the notes of a gym about one customer.
            Read the old notes and the new visit, then write the complete new notes.
            Keep only the facts that are still useful next month.
            If a fact changed, keep only the new one.
            One short line for each fact, for example: health: left knee, no jumps
            Write only the notes, with no title.""";
        return ask("notes-" + number, system,
            "<notes>\n" + notes + "\n</notes>\n<visit>\n" + visit + "\n</visit>");
    }

    public static void main(String[] args) throws IOException {
        // Step 1: after the first visit, Claude writes the notes
        String[] visits = Files.readString(Path.of("sessions.md")).split("# Visit ");
        String notes = update(1, "(no notes yet)", visits[1]);
        System.out.println("After visit 1:\n" + notes + "\n");

        // Step 2: after each new visit, Claude updates them
        for (int i = 2; i <= 4; i++) {
            notes = update(i, notes, visits[i]);
            System.out.println("After visit " + i + ":\n" + notes + "\n");
        }

        // Step 3: a new conversation, with the notes only
        String system = "You are the assistant of a gym. Two short sentences.\n"
            + "Our notes about this customer:\n<notes>\n" + notes + "\n</notes>";
        System.out.println(ask("answer", system,
            "Hi, it's Sara. Which class did I book? And can I do boxing?"));
    }
}
