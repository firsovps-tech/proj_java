import java.util.*;
import java.util.concurrent.*;

public class Sum {
    static final long N = 1_000_000_000L;

    static long sum(long from, long to) {
        long s = 0;
        for (long i = from; i <= to; i++) s += i;
        return s;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        long start = System.nanoTime();
        System.out.println(sum(1, N) + " один поток: " + (System.nanoTime() - start) / 1_000_000 + " мс");

        start = System.nanoTime();
        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(cores);
        List<Future<Long>> parts = new ArrayList<>();
        for (int i = 0; i < cores; i++) {
            long from = N / cores * i + 1;
            long to = i == cores - 1 ? N : N / cores * (i + 1);
            parts.add(pool.submit(() -> sum(from, to)));
        }
        long total = 0;
        for (Future<Long> f : parts) total += f.get();
        pool.shutdown();
        System.out.println(total + " пул (" + cores + "): " + (System.nanoTime() - start) / 1_000_000 + " мс");
    }
}
