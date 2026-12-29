import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class ListFiles {
    public static void main(String[] args) throws IOException {
        long total = 0;
        try (Stream<Path> files = Files.list(Path.of(args.length > 0 ? args[0] : "."))) {
            for (Path p : files.toList()) {
                if (!Files.isRegularFile(p)) continue;
                long size = Files.size(p);
                total += size;
                System.out.println(p.getFileName() + " " + size);
            }
        }
        System.out.println("всего: " + total);
    }
}
