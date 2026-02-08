class Entry<T> {
    T value;
    long expiryTime; // -1 means no expiry

    Entry(T value, long expiryTime) {
        this.value = value;
        this.expiryTime = expiryTime;
    }
}

class InMemoryDatabase<T> {

    private Map<Integer, Entry<T>> store = new HashMap<>();

    public void put(Integer key, T value, Long ttl) {
        long expiry = (ttl == null) ? -1 : System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiry));
    }

    public Entry<T> get(Integer key) {
        return store.get(key);
    }

    public void delete(Integer key) {
        store.remove(key);
    }
}
