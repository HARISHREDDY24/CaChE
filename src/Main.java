public class Main {

    public static void main(String[] args) {

        Database<String, String> db = new Database<>();

        DistributionStrategy<String> strategy = new ModuloDistributionStrategy<>();
        EvictionPolicy<String> evictionPolicy = new LRUEvictionPolicy<>();

        CacheService<String, String> cache = new CacheService<>(3, 2, strategy, evictionPolicy, db);

        cache.put("A", "Apple");
        cache.put("B", "Ball");
        cache.put("C", "Cat");

        System.out.println(cache.get("A")); // cache hit
        System.out.println(cache.get("D")); // cache miss
    }
}