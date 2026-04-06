import java.util.HashMap;
import java.util.Map;

public class Database<K, V> {

    private final Map<K, V> db = new HashMap<>();

    public V get(K key) {
        System.out.println("Fetching from DB: " + key);
        return db.get(key);
    }

    public void put(K key, V value) {
        db.put(key, value);
    }
}