class InMemoryDatabase<T> {

    private final Map<Integer, Entry<T>> store = new HashMap<>();

    public synchronized void put(Integer key, T value, Long ttl) {
        long expiry = (ttl == null) ? -1 : System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiry));
    }

    public synchronized T get(Integer key) {
        Entry<T> entry = store.get(key);
        if (entry == null) return null;

        if (entry.expiryTime != -1 &&
            System.currentTimeMillis() > entry.expiryTime) {
            store.remove(key);
            return null;
        }
        return entry.value;
    }

    public synchronized void delete(Integer key) {
        store.remove(key);
    }
}

