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

