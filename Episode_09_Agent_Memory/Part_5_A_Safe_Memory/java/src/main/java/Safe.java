import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.Duration;
import java.time.Instant;

public class Safe {
    static final Path ROOT = Path.of("safe", "customer-17").toAbsolutePath();

    static Path check(String path) {
        if (!path.startsWith("/memories/")) {
            throw new SecurityException("only /memories is allowed");
        }
        String name = path.substring("/memories/".length());
        Path file = ROOT.resolve(name).normalize();
        if (!file.startsWith(ROOT)) {
            throw new SecurityException("outside the folder of this customer");
        }
        return file;
    }

    static String create(String path, String text) throws IOException {
        Path file;
        try {
            file = check(path);
        } catch (SecurityException problem) {
            return "Error: " + problem.getMessage();
        }
        if (text.length() > 2000) {
            return "Error: too long, write a shorter note";
        }
        if (text.matches("(?s).*\\d([ -]?\\d){12,18}.*")) {
            return "Error: never write a card number";
        }
        Files.createDirectories(file.getParent());
        Files.writeString(file, text);
        return "File created successfully at: " + path;
    }

    static void clean(int days) throws IOException {
        Instant limit = Instant.now().minus(Duration.ofDays(days));
        try (var files = Files.list(ROOT)) {
            for (Path file : files.sorted().toList()) {
                boolean old = Files.getLastModifiedTime(file).toInstant().isBefore(limit);
                System.out.println((old ? "deleted: " : "kept: ") + file.getFileName());
                if (old) {
                    Files.delete(file);
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        // Step 1: a good path, and two bad ones
        System.out.println(create("/memories/health.md", "left knee, no jumps"));
        System.out.println(create("/memories/../customer-42/health.md", "hello"));
        System.out.println(create("/etc/passwd", "hello"));

        // Step 2: a secret, and a very long note
        System.out.println(create("/memories/pay.md", "card 4111 1111 1111 1111"));
        System.out.println(create("/memories/chat.md", "bla ".repeat(1000)));

        // Step 3: an old note
        create("/memories/holiday.md", "on holiday this week");
        Instant before = Instant.now().minus(Duration.ofDays(200));
        Files.setLastModifiedTime(check("/memories/holiday.md"), FileTime.from(before));
        clean(180);
    }
}
