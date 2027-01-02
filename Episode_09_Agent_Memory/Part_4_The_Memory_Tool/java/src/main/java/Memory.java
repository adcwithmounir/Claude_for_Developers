import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.ObjectMappers;
import com.anthropic.models.messages.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Memory {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();

    static String run(Map<String, Object> call) throws IOException {
        String path = "" + call.get("path");
        if (!path.startsWith("/memories") || path.contains("..")) {
            return "Error: this path isn't allowed";
        }
        Path file = Path.of("." + path);
        switch ("" + call.get("command")) {
            case "view":
                if (Files.isRegularFile(file)) {
                    return Files.readString(file);
                }
                Files.createDirectories(Path.of("memories"));
                try (var files = Files.list(Path.of("memories"))) {
                    return "Files in /memories: "
                        + files.map(name -> "/" + name).sorted().toList();
                }
            case "create":
                Files.createDirectories(file.getParent());
                Files.writeString(file, "" + call.get("file_text"));
                return "File created successfully at: " + path;
            case "str_replace":
                String text = Files.exists(file) ? Files.readString(file) : "";
                String old = "" + call.get("old_str");
                if (!text.contains(old)) {
                    return "Error: old_str isn't in the file";
                }
                Files.writeString(file, text.replace(old, "" + call.get("new_str")));
                return "The memory file has been edited.";
            default:
                return "Error: use view, create or str_replace";
        }
    }

    static Message ask(String name, List<MessageParam> messages) throws IOException {
        Path file = Path.of("memory-" + name + ".json");
        var mapper = ObjectMappers.jsonMapper();
        if (!Files.exists(file)) {
            var answer = client.messages().create(MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(4000)
                .system("You are the assistant of a gym. Answer in one short sentence. "
                    + "In your memory, write only the facts about the customer.")
                .addTool(MemoryTool20250818.builder().build())
                .messages(messages)
                .build());
            Files.writeString(file, mapper.writeValueAsString(answer));
        }
        return mapper.readValue(Files.readString(file), Message.class);
    }

    static void chat(String name, String question) throws IOException {
        System.out.println("SARA: " + question);
        List<MessageParam> messages = new ArrayList<>();
        messages.add(MessageParam.ofUser(question));
        for (int turn = 1; turn <= 10; turn++) {
            Message answer = ask(name + "-" + turn, messages);
            messages.add(answer.toParam());
            List<ContentBlockParam> results = new ArrayList<>();
            for (var block : answer.content()) {
                block.text().ifPresent(part ->
                    System.out.println("CLAUDE: " + part.text()));
                if (block.isToolUse()) {
                    ToolUseBlock use = block.asToolUse();
                    Map<String, Object> call = use._input().convert(Map.class);
                    System.out.println(
                        "MEMORY: " + call.get("command") + " " + call.get("path"));
                    results.add(ContentBlockParam.ofToolResult(
                        ToolResultBlockParam.builder()
                            .toolUseId(use.id())
                            .content(run(call))
                            .build()));
                }
            }
            if (results.isEmpty()) {
                break;
            }
            messages.add(MessageParam.ofUserOfContentBlockParams(results));
        }
        System.out.println();
    }

    static void showFiles() throws IOException {
        try (var files = Files.list(Path.of("memories"))) {
            for (Path file : files.sorted().toList()) {
                System.out.println("--- " + file + "\n" + Files.readString(file) + "\n");
            }
        }
    }

    public static void main(String[] args) throws IOException {
        // Step 1: the first visit
        chat("first",
            "Hi, I'm Sara. My left knee hurts, so no jumps. I like quiet classes.");
        showFiles();

        // Step 2: a new conversation
        chat("second", "Hi, it's Sara. Which class is good for me, boxing or yoga?");

        // Step 3: a fact changes
        chat("third", "Hi, it's Sara. My knee is fine now, and I can jump again.");
        showFiles();
    }
}
