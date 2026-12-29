package hse.study.homework02;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public final class DirectoryReport {
    private DirectoryReport() {}

    public static long printFilesAndTotal(Path directory) throws IOException {
        long total = 0;
        try (Stream<Path> paths = Files.list(directory)) {
            for (Path path : paths.toList()) {
                if (Files.isRegularFile(path)) {
                    long size = Files.size(path);
                    System.out.printf("%s — %d байт%n", path.getFileName(), size);
                    total += size;
                }
            }
        }
        System.out.println("Итого: " + total + " байт");
        return total;
    }

    public static void main(String[] args) throws IOException {
        printFilesAndTotal(Path.of(args.length > 0 ? args[0] : "."));
    }
}
