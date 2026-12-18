package Lab04;

import java.util.LinkedHashMap;
import java.util.Objects;

public class Cache<K, V> {
    private record Entry<V>(V value, long expiresAt) {}

    private final LinkedHashMap<K, Entry<V>> entries = new LinkedHashMap<>();
    private final int capacity;
    private final long lifetimeMillis;

    public Cache(int capacity, long lifetimeMillis) {
        if (capacity <= 0 || lifetimeMillis <= 0) {
            throw new IllegalArgumentException("Місткість і час життя мають бути додатними.");
        }
        this.capacity = capacity;
        this.lifetimeMillis = lifetimeMillis;
    }

    public void put(K key, V value) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        removeExpired();

        long expiresAt = System.currentTimeMillis() + lifetimeMillis;
        entries.putLast(key, new Entry<>(value, expiresAt));
        if (entries.size() > capacity) {
            entries.pollFirstEntry();
        }
    }

    public V get(K key) {
        Objects.requireNonNull(key);
        removeExpired();
        Entry<V> entry = entries.get(key);
        if (entry == null) {
            return null;
        }
        return entry.value();
    }

    public int size() {
        removeExpired();
        return entries.size();
    }

    private void removeExpired() {
        long now = System.currentTimeMillis();
        while (!entries.isEmpty()) {
            Entry<V> oldest = entries.firstEntry().getValue();
            if (oldest.expiresAt() > now) {
                break;
            }
            entries.pollFirstEntry();
        }
    }
}
