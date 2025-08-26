public class Manager<K,V> {
   private final CustomMap<K,V> map = new CustomMap(100);
    private final Trancation<K,V> trancation = new Trancation(10);

    public void set(K key, V value) {
        map.put(key, value);
    }

    public V get(K key){
        return map.get(key);
    }

    public void unset(K key) {
        map.unset(key);
    }

    public void count(V value) {
        System.out.println(map.count(value));
    }

    public void begin() {
        trancation.push(map.copyEntries());
    }

    public void rollback() {
        Entry<K,V>[] snapshot = trancation.pop();
        if (snapshot == null) return;
        map.restore(snapshot);
    }

    public void commit() {
        trancation.clear();
    }
}
