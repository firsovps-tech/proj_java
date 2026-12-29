import java.util.*;

public class MinCollection<T extends Comparable<? super T>> extends AbstractCollection<T> {
    private final List<T> list = new ArrayList<>();

    @Override
    public boolean add(T x) {
        return list.add(Objects.requireNonNull(x));
    }

    @Override
    public Iterator<T> iterator() {
        return list.iterator();
    }

    @Override
    public int size() {
        return list.size();
    }

    public T get() {
        if (list.isEmpty()) return null;
        T min = Collections.min(list);
        list.remove(min);
        return min;
    }

    public static void main(String[] args) {
        MinCollection<Integer> c = new MinCollection<>();
        c.addAll(List.of(5, 1, 3));
        for (int i = 0; i < 4; i++) System.out.println(c.get());
    }
}
