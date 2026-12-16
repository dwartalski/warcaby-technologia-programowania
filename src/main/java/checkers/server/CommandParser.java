package checkers.server;

import checkers.protocol.Protocol;
import checkers.rules.Move;

/** Turns a line sent by a client into a {@link Command}. */
public class CommandParser {

    public Command parse(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Empty command");
        }
        String[] parts = line.trim().split("\\s+");
        String name = parts[0].toUpperCase();
        if (name.equals(Protocol.MOVE)) {
            if (parts.length != 2) {
                throw new IllegalArgumentException("Usage: MOVE A3-B4");
            }
            return new MoveCommand(Move.parse(parts[1]));
        }
        throw new IllegalArgumentException("Unknown command: " + parts[0]);
    }
}
