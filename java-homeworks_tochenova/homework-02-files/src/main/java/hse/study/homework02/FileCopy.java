package hse.study.homework02;

import java.io.*;
import java.nio.file.*;

public final class FileCopy {
    private FileCopy() {}

    public static long copyByteByByte(Path source, Path target) throws IOException {
        long start = System.nanoTime();
        try (InputStream in = Files.newInputStream(source);
             OutputStream out = Files.newOutputStream(target)) {
            int value;
            while ((value = in.read()) != -1) out.write(value);
        }
        return System.nanoTime() - start;
    }

    public static long copyBuffered(Path source, Path target) throws IOException {
        long start = System.nanoTime();
        try (InputStream in = new BufferedInputStream(Files.newInputStream(source));
             OutputStream out = Files.newOutputStream(target)) {
            int value;
            while ((value = in.read()) != -1) out.write(value);
        }
        return System.nanoTime() - start;
    }

    public static void main(String[] args) throws IOException {
        Path source = Path.of(args.length > 0 ? args[0] : "src/main/resources/russian.txt");
        Path plain = Path.of("copy-plain.txt");
        Path buffered = Path.of("copy-buffered.txt");
        long t1 = copyByteByByte(source, plain);
        long t2 = copyBuffered(source, buffered);
        if (t2 == 0) t2 = 1;
        System.out.printf("Без буфера: %,d нс%nС буфером: %,d нс%nУскорение: %.2f раза%n",
                t1, t2, (double)t1/t2);
        System.out.println("Копии совпадают: " +
                (Files.mismatch(source, plain) == -1 && Files.mismatch(source, buffered) == -1));
        // Фактическое ускорение зависит от размера файла, ОС, диска и прогрева JVM.
    }
}
