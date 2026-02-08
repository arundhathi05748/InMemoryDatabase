class InMemoryDatabase<T> {

    private volatile boolean running = true;

    public void stop() {
        running = false;
    }

    public void start() {
        running = true;
    }

    private void checkRunning() {
        if (!running)
            throw new RuntimeException("Database stopped");
    }

    public synchronized void put(Integer key, T value, Long ttl) {
        checkRunning();
        store.put(key, new Entry<>(value, -1));
    }
}

