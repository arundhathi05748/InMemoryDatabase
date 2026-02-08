import java.util.concurrent.ConcurrentHashMap;

class InMemoryDatabase<T> {

    private final ConcurrentHashMap<Integer, Entry<T>> store
            = new ConcurrentHashMap<>();

    public T get(Integer key) {
        Entry<T> entry = store.get(key);
        if (entry == null) return null;

        if (entry.expiryTime != -1 &&
            System.currentTimeMillis() > entry.expiryTime) {
            store.remove(key);
            return null;
        }
        return entry.value;
    }
}

