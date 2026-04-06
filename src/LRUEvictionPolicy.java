import java.util.*;

public class LRUEvictionPolicy<K> implements EvictionPolicy<K> {

    private final Deque<K> deque = new LinkedList<>();
    private final Set<K> set = new HashSet<>();

    @Override
    public void keyAccessed(K key) {
        if (set.contains(key)) {
            deque.remove(key);
        }
        deque.addLast(key);
        set.add(key);
    }

    @Override
    public K evictKey() {
        K key = deque.pollFirst();
        if (key != null) {
            set.remove(key);
        }
        return key;
    }
}