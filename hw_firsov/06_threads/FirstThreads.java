public class FirstThreads {
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            int id = i;
            threads[i] = new Thread(() -> {
                for (int step = 1; step <= 5; step++) System.out.println("поток " + id + " шаг " + step);
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
    }
}
