
package hse.study.homework03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ThreadHomeworkTest {
    @Test void synchronizedCounterNeverLosesUpdates() throws Exception {
        SynchronizedCounter counter = new SynchronizedCounter();
        Thread[] threads = new Thread[4];
        for (int i = 0; i < 4; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100_000; j++) counter.increment();
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        assertEquals(400_000, counter.get());
    }

    @Test void parallelSumMatchesMathematicalResult() throws Exception {
        assertEquals(500_000_000_500_000_000L, ParallelSum.parallel());
    }
}
