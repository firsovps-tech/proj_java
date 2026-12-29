package hse.study.homework03;

public final class SynchronizedCounter {
    private int value;
    private final Object lock = new Object();

    public void increment() {
        synchronized (lock) { value++; }
    }

    public int get() { synchronized (lock) { return value; } }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedCounter counter = new SynchronizedCounter();
        Thread[] threads = new Thread[4];
        long start = System.nanoTime();
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1_000_000; j++) counter.increment();
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        long elapsed = System.nanoTime() - start;
        System.out.println("Результат: " + counter.get());
        System.out.println("Время: " + elapsed + " нс");
        if (counter.get() != 4_000_000) throw new AssertionError("Счётчик потерял инкременты");
    }
}
