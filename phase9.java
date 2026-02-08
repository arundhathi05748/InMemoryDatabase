class DatabaseStoppedException extends RuntimeException {
    DatabaseStoppedException(String msg) { super(msg); }
}

class KeyNotFoundException extends RuntimeException {
    KeyNotFoundException(String msg) { super(msg); }
}

