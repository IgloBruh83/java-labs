package Lab02;

import java.util.LinkedHashMap;
import java.util.Objects;

public class Cache {
    private record Entry(Object value, long expiresAt) {}

    private final LinkedHashMap<Object, Entry> entries = new LinkedHashMap<>();
    private final int capacity;
    private final long lifetimeMillis;

    public Cache(int capacity, long lifetimeMillis) {
        if (capacity <= 0 || lifetimeMillis <= 0) {
            throw new IllegalArgumentException("Місткість і час життя мають бути додатними.");
        }
        this.capacity = capacity;
        this.lifetimeMillis = lifetimeMillis;
    }

    public void put(Object key, Object value) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        removeExpired();

        long expiresAt = System.currentTimeMillis() + lifetimeMillis;
        entries.putLast(key, new Entry(value, expiresAt));
        if (entries.size() > capacity) {
            entries.pollFirstEntry();
        }
    }

    public Object get(Object key) {
        Objects.requireNonNull(key);
        removeExpired();
        Entry entry = entries.get(key);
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
            Entry oldest = entries.firstEntry().getValue();
            if (oldest.expiresAt() > now) {
                break;
            }
            entries.pollFirstEntry();
        }
    }
}
