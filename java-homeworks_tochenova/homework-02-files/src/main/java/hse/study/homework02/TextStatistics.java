package hse.study.homework02;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public final class TextStatistics {
    public record Statistics(int lines, int words, int letters) {}

    private TextStatistics() {}

    public static Statistics count(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file);
        int words = 0, letters = 0;
        for (String line : lines) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) words += trimmed.split("\\s+").length;
            for (int i = 0; i < line.length(); i++) {
                if (Character.isLetter(line.charAt(i))) letters++;
            }
        }
        return new Statistics(lines.size(), words, letters);
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "src/main/resources/russian.txt");
        Statistics s = count(file);
        System.out.printf("Строк: %d%nСлов: %d%nБукв: %d%n", s.lines(), s.words(), s.letters());
    }
}
