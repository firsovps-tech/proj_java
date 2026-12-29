import java.util.concurrent.atomic.AtomicInteger;

public class RaceCondition {
    static final Object lock = new Object();
    static final AtomicInteger atomic = new AtomicInteger();
    static int counter = 0;

    static long run(Runnable inc) throws InterruptedException {
        long start = System.nanoTime();
        Thread[] threads = new Thread[4];
        for (int i = 0; i < 4; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1_000_000; j++) inc.run();
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        return (System.nanoTime() - start) / 1_000_000;
    }

    public static void main(String[] args) throws InterruptedException {
        long a = run(atomic::incrementAndGet);
        long s = run(() -> {
            synchronized (lock) {
                counter++;
            }
        });
        System.out.println("atomic: " + atomic.get() + ", " + a + " мс");
        System.out.println("synchronized: " + counter + ", " + s + " мс");
    }
}
