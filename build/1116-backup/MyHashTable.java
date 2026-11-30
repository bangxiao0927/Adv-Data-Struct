public class MyHashTable<K, V> {
    private static class Entry<K, V> {
        final K key;
        final DLList<V> values = new DLList<>();
        final Entry<K, V> next;

        Entry(K key, Entry<K, V> next) {
            this.key = key;
            this.next = next;
        }
    }

    @SuppressWarnings("unchecked")
    private final Entry<K, V>[] buckets = (Entry<K, V>[]) new Entry<?, ?>[100];

    private Entry<K, V> find(K key, int index) {
        Entry<K, V> entry = buckets[index];
        while (entry != null) {
            if (entry.key.equals(key)) {
                return entry;
            }
            entry = entry.next;
        }
        return null;
    }

    public void put(K key, V value) {
        int index = Math.floorMod(key.hashCode(), buckets.length);
        Entry<K, V> entry = find(key, index);
      
        if (entry == null) {
            entry = new Entry<>(key, buckets[index]);
            buckets[index] = entry;
        }
        entry.values.add(value);
    }

    public DLList<V> get(K key) {
        int index = Math.floorMod(key.hashCode(), buckets.length);
        Entry<K, V> entry = find(key, index);
        if (entry == null) {
            return null;
        }
        return entry.values;
    }
}
