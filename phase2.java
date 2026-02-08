import java.util.HashMap;
import java.util.Map;

class InMemoryDatabase<T> {

    private Map<Integer, T> store = new HashMap<>();

    public void put(Integer key, T value) {
        store.put(key, value);
    }

    public T get(Integer key) {
        return store.get(key);
    }

    public void delete(Integer key) {
        store.remove(key);
    }
}

