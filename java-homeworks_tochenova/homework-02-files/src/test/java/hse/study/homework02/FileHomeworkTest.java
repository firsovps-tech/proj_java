
package hse.study.homework02;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

class FileHomeworkTest {
    @TempDir Path temp;

    @Test void countsUtf8RussianText() throws Exception {
        Path file = temp.resolve("russian.txt");
        Files.writeString(file, "Привет мир\nЯ изучаю Java\nЭто тестовый файл\n");
        TextStatistics.Statistics result = TextStatistics.count(file);
        assertEquals(3, result.lines());
        assertEquals(8, result.words());
        assertEquals(35, result.letters());
    }

    @Test void bothCopyMethodsProduceIdenticalFiles() throws Exception {
        Path source = temp.resolve("source.txt");
        Path a = temp.resolve("a.txt"), b = temp.resolve("b.txt");
        Files.writeString(source, "Русский текст UTF-8\\nSecond line");
        FileCopy.copyByteByByte(source, a);
        FileCopy.copyBuffered(source, b);
        assertEquals(-1, Files.mismatch(source, a));
        assertEquals(-1, Files.mismatch(source, b));
    }

    @Test void directoryTotalIncludesRegularFiles() throws Exception {
        Files.writeString(temp.resolve("a.txt"), "123");
        Files.writeString(temp.resolve("b.txt"), "12345");
        assertEquals(8, DirectoryReport.printFilesAndTotal(temp));
    }
}
