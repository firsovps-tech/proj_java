package hse.study.homework03;

import java.util.*;
import java.util.concurrent.*;

public final class ParallelSum {
    static final long N = 1_000_000_000L;

    public static long sequential() {
        long sum = 0;
        for (long i = 1; i <= N; i++) sum += i;
        return sum;
    }

    public static long parallel() throws InterruptedException, ExecutionException {
        int workers = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(workers);
        try {
            List<Future<Long>> futures = new ArrayList<>();
            long chunk = N / workers;
            for (int i = 0; i < workers; i++) {
                long from = i * chunk + 1;
                long to = (i == workers - 1) ? N : (i + 1L) * chunk;
                Callable<Long> task = () -> {
                    long subtotal = 0;
                    for (long n = from; n <= to; n++) subtotal += n;
                    return subtotal;
                };
                futures.add(pool.submit(task));
            }
            long total = 0;
            for (Future<Long> future : futures) total += future.get();
            return total;
        } finally {
            pool.shutdown();
        }
    }

    public static void main(String[] args) throws Exception {
        long start = System.nanoTime();
        long one = sequential();
        long oneTime = System.nanoTime() - start;
        start = System.nanoTime();
        long many = parallel();
        long manyTime = System.nanoTime() - start;
        System.out.println("Один поток: " + one + " за " + oneTime + " нс");
        System.out.println("Пул потоков: " + many + " за " + manyTime + " нс");
        System.out.println("Совпадают: " + (one == many));
        System.out.printf("Ускорение: %.2f раза%n", (double) oneTime / manyTime);
    }
}
