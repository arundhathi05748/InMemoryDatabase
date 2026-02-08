enum CommandType {
    PUT, GET, DELETE, START, STOP, EXIT
}

class Command {
    CommandType type;
    Integer key;
    String rawValue;
    Long ttl;

    Command(CommandType type, Integer key, String rawValue, Long ttl) {
        this.type = type;
        this.key = key;
        this.rawValue = rawValue;
        this.ttl = ttl;
    }
}

class InvalidCommandException extends RuntimeException {
    InvalidCommandException(String msg) {
        super(msg);
    }
}

class CommandParser {

    Command parse(String input) {
        if (input == null || input.trim().isEmpty())
            throw new InvalidCommandException("Empty command");

        String[] parts = input.trim().split("\\s+");

        CommandType type;
        try {
            type = CommandType.valueOf(parts[0].toUpperCase());
        } catch (Exception e) {
            throw new InvalidCommandException("Invalid command");
        }

        Integer key = null;
        String value = null;
        Long ttl = null;

        if (type == CommandType.PUT) {
            if (parts.length < 3)
                throw new InvalidCommandException("PUT requires key and value");

            key = Integer.parseInt(parts[1]);
            value = parts[2];

            if (parts.length == 4)
                ttl = Long.parseLong(parts[3]);
        } 
        else if (type == CommandType.GET || type == CommandType.DELETE) {
            key = Integer.parseInt(parts[1]);
        }

        return new Command(type, key, value, ttl);
    }
}
