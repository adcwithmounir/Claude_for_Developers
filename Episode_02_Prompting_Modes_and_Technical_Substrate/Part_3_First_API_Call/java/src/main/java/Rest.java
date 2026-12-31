import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.errors.UnauthorizedException;
import com.anthropic.models.messages.MessageCreateParams;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Rest {
    public static void main(String[] args) throws Exception {
        // Step 1: REST, without the library of Anthropic
        String body = """
            {
              "model": "claude-haiku-5-5",
              "max_tokens": 1000,
              "messages": [
                {"role": "user", "content": "Say hello to Sara, in five words."}
              ]
            }""";
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.anthropic.com/v1/messages"))
            .header("Authorization", "Bearer " + System.getenv("ANTHROPIC_API_KEY"))
            .header("anthropic-version", "2026-10-21")
            .header("content-type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(body))
            .build();
        HttpResponse<String> response = HttpClient.newHttpClient()
            .send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("status: " + response.statusCode());
        ObjectMapper json = new ObjectMapper();
        System.out.println(json.readTree(response.body()).toPrettyString());

        // Step 2: the same request, with the library
        AnthropicClient client = AnthropicOkHttpClient.fromEnv();
        MessageCreateParams hello = MessageCreateParams.builder()
            .model("claude-haiku-5-5")
            .maxTokens(1000)
            .addUserMessage("Say hello to Sara, in five words.")
            .build();
        client.messages().create(hello).content().forEach(block ->
            block.text().ifPresent(text ->
                System.out.println("library: " + text.text())));

        // Step 3: a wrong key
        AnthropicClient wrong = AnthropicOkHttpClient.builder()
            .fromEnv()
            .apiKey("wrong-key")
            .build();
        try {
            wrong.messages().create(hello);
        } catch (UnauthorizedException error) {
            System.out.println("error " + error.statusCode() + " - check your API key");
        }
    }
}
