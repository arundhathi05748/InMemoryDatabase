class CleanerThread extends Thread {

    private InMemoryDatabase<?> db;

    CleanerThread(InMemoryDatabase<?> db) {
        this.db = db;
    }

    public void run() {
        while (true) {
            db.cleanup();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {}
        }
    }
}
