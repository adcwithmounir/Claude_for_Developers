import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.errors.BadRequestException;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.OutputConfig;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Blocks {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final String PLAN = """
        One room is free tonight, from 6 to 9 pm, for yoga, boxing and dance.
        Each class takes one hour. Tom teaches boxing and dance.
        He needs one hour of rest between his two classes. Dance is not the last class.
        Give me the timetable, one line for each class, and nothing else.""";
    static final String CHANGE =
        "Mia will teach boxing tonight, but she can only come at 6 pm. New timetable?";

    static MessageCreateParams.Builder request() {
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(16000)
            .outputConfig(OutputConfig.builder().effort(OutputConfig.Effort.HIGH).build())
            .addUserMessage(PLAN);
    }

    static void follow(String name, String saved) throws IOException {
        Path file = Path.of(name + ".txt");
        if (!Files.exists(file)) {
            Message first = ObjectMappers.jsonMapper().readValue(saved, Message.class);
            StringBuilder text = new StringBuilder();
            try {
                Message answer = client.messages().create(request()
                    .addMessage(first)
                    .addUserMessage(CHANGE)
                    .build());
                answer.content().forEach(block ->
                    block.text().ifPresent(part -> text.append(part.text())));
            } catch (BadRequestException error) {
                text.append("error ").append(error.getMessage());
            }
            Files.writeString(file, text);
        }
        System.out.println("--- " + name + "\n" + Files.readString(file) + "\n");
    }

    public static void main(String[] args) throws IOException {
        // Step 1: a first answer, saved with all its blocks
        Path file = Path.of("plan.json");
        if (!Files.exists(file)) {
            Message answer = client.messages().create(request().build());
            String json = ObjectMappers.jsonMapper().writeValueAsString(answer);
            Files.writeString(file, json);
        }
        String saved = Files.readString(file);
        Message first = ObjectMappers.jsonMapper().readValue(saved, Message.class);
        first.content().forEach(block -> {
            block.thinking().ifPresent(part -> System.out.printf(
                "thinking block, text: %d characters, signature: %d characters%n",
                part.thinking().length(), part.signature().length()));
            block.text().ifPresent(part ->
                System.out.println("text block:\n" + part.text() + "\n"));
        });

        // Step 2: the next question, with the complete answer in the history
        follow("complete", saved);

        // Step 3: the same blocks, but the signature is cut
        String cut = saved.replaceAll("(\"signature\":\"[^\"]{100})[^\"]*", "$1");
        follow("cut", cut);
    }
}
