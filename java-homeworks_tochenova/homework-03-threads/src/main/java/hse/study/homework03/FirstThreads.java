package hse.study.homework03;

public final class FirstThreads {
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[10];
        for (int i = 0; i < threads.length; i++) {
            final int number = i + 1;
            threads[i] = new Thread(() -> {
                for (int step = 1; step <= 5; step++) {
                    System.out.printf("Поток %d, шаг %d%n", number, step);
                }
            }, "worker-" + number);
            threads[i].start();
        }
        for (Thread thread : threads) thread.join();
        System.out.println("Все потоки завершены");
    }
}
