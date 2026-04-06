import java.util.ArrayList;
import java.util.List;

public class CacheService<K, V> {

    private final List<CacheNode<K, V>> nodes;
    private final DistributionStrategy<K> strategy;
    private final Database<K, V> database;

    public CacheService(int numNodes, int capacityPerNode,
            DistributionStrategy<K> strategy,
            EvictionPolicy<K> evictionPolicy,
            Database<K, V> database) {

        this.nodes = new ArrayList<>();
        this.strategy = strategy;
        this.database = database;

        for (int i = 0; i < numNodes; i++) {
            nodes.add(new CacheNode<>(capacityPerNode, evictionPolicy));
        }
    }

    public V get(K key) {
        int index = strategy.getNodeIndex(key, nodes.size());
        CacheNode<K, V> node = nodes.get(index);

        V value = node.get(key);

        if (value == null) {
            // Cache miss
            value = database.get(key);

            if (value != null) {
                node.put(key, value);
            }
        }

        return value;
    }

    public void put(K key, V value) {
        int index = strategy.getNodeIndex(key, nodes.size());
        CacheNode<K, V> node = nodes.get(index);

        node.put(key, value);
        database.put(key, value); // assume write-through
    }
}