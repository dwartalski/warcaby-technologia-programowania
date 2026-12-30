package checkers.rules;

import checkers.model.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Move {
    private final List<Position> path;

    public Move(Position from, Position to) {
        this(List.of(from, to));
    }

    public Move(List<Position> path) {
        if (path == null || path.size() < 2) {
            throw new IllegalArgumentException("Move needs at least two fields");
        }
        this.path = List.copyOf(path);
    }

    public static Move parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Wrong move: null");
        }
        String[] parts = text.trim().split("-", -1);
        if (parts.length < 2) {
            throw new IllegalArgumentException("Wrong move: " + text);
        }
        List<Position> path = new ArrayList<>();
        for (String part : parts) {
            path.add(Position.parse(part));
        }
        return new Move(path);
    }

    public Position getFrom() {
        return path.get(0);
    }

    public Position getTo() {
        return path.get(path.size() - 1);
    }

    public List<Position> getPath() {
        return path;
    }

    public int columnDelta() {
        return getTo().getColumn() - getFrom().getColumn();
    }

    public int rowDelta() {
        return getTo().getRow() - getFrom().getRow();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Move)) return false;
        return path.equals(((Move) o).path);
    }

    @Override
    public int hashCode() {
        return Objects.hash(path);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Position position : path) {
            if (sb.length() > 0) {
                sb.append('-');
            }
            sb.append(position);
        }
        return sb.toString();
    }
}
