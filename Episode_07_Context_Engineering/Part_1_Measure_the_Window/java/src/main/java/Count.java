import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCountTokensParams;
import com.anthropic.models.messages.MessageParam;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Count {
    static AnthropicClient client = AnthropicOkHttpClient.fromEnv();
    static final long LIMIT = 3000;

    static long count(String name, List<MessageParam> messages) throws IOException {
        Path file = Path.of("count-" + name + ".txt");
        if (!Files.exists(file)) {
            var request = MessageCountTokensParams.builder()
                .model("claude-haiku-5-5")
                .messages(messages)
                .build();
            long tokens = client.messages().countTokens(request).inputTokens();
            Files.writeString(file, "" + tokens);
        }
        return Long.parseLong(Files.readString(file));
    }

    static List<MessageParam> readChat() throws IOException {
        List<MessageParam> messages = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("chat.md"))) {
            String[] part = line.split(": ", 2);
            messages.add(part[0].equals("user") ? MessageParam.ofUser(part[1])
                : MessageParam.ofAssistant(part[1]));
        }
        return messages;
    }

    static String timetable(int size) {
        StringBuilder lines = new StringBuilder();
        for (int n = 1; n <= size; n++) {
            lines.append("class " + n + ": yoga, 18:00, room 2, with Lea\n");
        }
        return lines.toString();
    }

    public static void main(String[] args) throws IOException {
        // Step 1: count one question
        List<MessageParam> chat = readChat();
        long first = count("first", chat.subList(0, 1));
        System.out.println("first question: " + first + " tokens");

        // Step 2: what we send at each request
        long total = 0;
        for (int end = 1; end < chat.size(); end += 2) {
            long tokens = count("chat-" + end, chat.subList(0, end));
            total += tokens;
            System.out.println(end + " messages: " + tokens + " tokens");
        }
        System.out.println("all the requests: " + total + " tokens");

        // Step 3: a small result in the test, a big one in real life
        for (var test : List.of(Map.entry("test", 5), Map.entry("real", 200))) {
            List<MessageParam> messages = new ArrayList<>(chat);
            messages.add(MessageParam.ofUser(timetable(test.getValue())));
            long tokens = count(test.getKey(), messages);
            String answer = tokens <= LIMIT ? "send" : "too big, don't send";
            System.out.println(test + " classes: " + tokens + " tokens -> " + answer);
        }
    }
}
