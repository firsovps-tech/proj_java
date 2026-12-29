import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class Count {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(args.length > 0 ? args[0] : "text.txt"));
        int words = 0, letters = 0;
        for (String line : lines) {
            if (!line.isBlank()) words += line.trim().split("\\s+").length;
            for (char c : line.toCharArray()) {
                if (Character.isLetter(c)) letters++;
            }
        }
        System.out.println("строк: " + lines.size() + ", слов: " + words + ", букв: " + letters);
    }
}
