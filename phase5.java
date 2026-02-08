class Worker extends Thread {
    InMemoryDatabase<String> db;

    Worker(InMemoryDatabase<String> db) {
        this.db = db;
    }

    public void run() {
        db.put(1, "hello", null);
        db.get(1);
    }
}

