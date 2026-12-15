package checkers.rules;

import checkers.model.Position;

import java.util.Objects;

public class Move {
    private final Position from;
    private final Position to;

    public Move(Position from, Position to) {
        this.from = Objects.requireNonNull(from);
        this.to = Objects.requireNonNull(to);
    }

    /** Parses a move written as "A3-B4". */
    public static Move parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Wrong move: null");
        }
        String[] parts = text.trim().split("-");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Wrong move: " + text);
        }
        return new Move(Position.parse(parts[0]), Position.parse(parts[1]));
    }

    public Position getFrom() {
        return from;
    }

    public Position getTo() {
        return to;
    }

    public int columnDelta() {
        return to.getColumn() - from.getColumn();
    }

    public int rowDelta() {
        return to.getRow() - from.getRow();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Move)) return false;
        Move other = (Move) o;
        return from.equals(other.from) && to.equals(other.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }

    @Override
    public String toString() {
        return from + "-" + to;
    }
}
