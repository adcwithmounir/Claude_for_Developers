import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.helpers.BetaRunnableTool;
import com.anthropic.models.beta.messages.*;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class Runner {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    @JsonClassDescription("The classes of one coach today: hour and sport.")
    static class GetClasses {
        @JsonPropertyDescription("The first name, for example Leo")
        public String coach;
    }

    @JsonClassDescription("All the coaches who can teach one sport.")
    static class FindCoaches {
        @JsonPropertyDescription("For example boxing")
        public String sport;
    }

    static BetaToolResultBlockParam.Content find(String kind, String word) {
        try (var lines = Files.lines(Path.of("gym.md"))) {
            return BetaToolResultBlockParam.Content.ofString(lines
                .filter(line -> line.startsWith(kind) && line.contains(word))
                .collect(Collectors.joining("\n")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static final BetaRunnableTool CLASSES = BetaRunnableTool.of(
        GetClasses.class, input -> find("class", input.coach));
    static final BetaRunnableTool COACHES = BetaRunnableTool.of(
        FindCoaches.class, input -> find("coach", input.sport));
    static final String SYSTEM = """
        You plan the classes of a gym. Use your tools, and never guess.
        A coach can teach only one class at the same hour.
        At the end, write one short line for each class, in plain text.""";

    static MessageCreateParams request(String goal) {
        return MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(4000)
            .system(SYSTEM)
            .addTool(CLASSES)
            .addTool(COACHES)
            .addUserMessage(goal)
            .build();
    }

    static void agent(String name, String goal, long turns) throws IOException {
        Path file = Path.of("runner-" + name + ".txt");
        if (!Files.exists(file)) {
            var log = new StringBuilder("goal: " + goal + "\n");
            var runner = client.beta().messages().toolRunner(
                ToolRunnerCreateParams.builder()
                    .initialMessageParams(request(goal))
                    .maxIterations(turns)
                    .thread(false)
                    .build());
            String reason = "";
            for (BetaMessage message : runner) {
                for (var block : message.content()) {
                    block.toolUse().ifPresent(call ->
                        log.append(call.name() + " " + call._input() + "\n"));
                    block.text().ifPresent(part -> log.append(part.text() + "\n"));
                }
                reason = message.stopReason().get().toString();
            }
            Files.writeString(file, log + "stop reason: " + reason + "\n");
        }
        System.out.println(Files.readString(file));
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the library reads our class
        String goal = "Leo is sick today. Who can take his classes?";
        var tool = request(goal).tools().get().get(0).asBetaTool();
        System.out.println(tool.name() + " " + tool._inputSchema());
        System.out.println();

        // Step 2: the library runs the loop
        agent("all", goal, 10);

        // Step 3: a limit that is too small
        agent("two", goal, 2);
    }
}
