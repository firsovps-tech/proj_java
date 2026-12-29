package hse.study.expro;

import java.util.PriorityQueue;

public class StrangeCollection<T extends Comparable<T>> {

    private final PriorityQueue<T> queue;

    public StrangeCollection() {
        this.queue = new PriorityQueue<>();
    }

    public void add(T element) {
        if (element != null) {
            queue.add(element);
        }
    }

    public T get() {
        return queue.poll();
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}