import java.io.*;

public class Copy {
    static long copy(InputStream in, OutputStream out) throws IOException {
        long start = System.nanoTime();
        try (in; out) {
            int b;
            while ((b = in.read()) != -1) out.write(b);
        }
        return System.nanoTime() - start;
    }

    // с буфером быстрее примерно в 10 раз (2 МБ: ~950 мс против ~90 мс)
    public static void main(String[] args) throws IOException {
        try (FileOutputStream f = new FileOutputStream("in.bin")) {
            f.write(new byte[2_000_000]);
        }
        long slow = copy(new FileInputStream("in.bin"), new FileOutputStream("out1.bin"));
        long fast = copy(new BufferedInputStream(new FileInputStream("in.bin")),
                new BufferedOutputStream(new FileOutputStream("out2.bin")));
        System.out.println(slow / 1_000_000 + " мс, " + fast / 1_000_000 + " мс, в " + slow / fast + " раз");
    }
}
