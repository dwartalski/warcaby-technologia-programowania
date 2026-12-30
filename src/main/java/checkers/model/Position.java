package checkers.model;

import java.util.Objects;

public class Position {
    private final int column;
    private final int row;

    public Position(int column, int row) {
        if (!isInside(column, row)) {
            throw new IllegalArgumentException("Position is outside the board");
        }
        this.column = column;
        this.row = row;
    }

    public static boolean isInside(int column, int row) {
        return column >= 0 && column < Board.SIZE && row >= 0 && row < Board.SIZE;
    }

    public static Position parse(String text) {
        if (text == null || text.trim().length() != 2) {
            throw new IllegalArgumentException("Wrong position: " + text);
        }
        String s = text.trim().toUpperCase();
        int column = s.charAt(0) - 'A';
        int row = s.charAt(1) - '1';
        if (!isInside(column, row)) {
            throw new IllegalArgumentException("Wrong position: " + text);
        }
        return new Position(column, row);
    }

    public int getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    public Position step(Direction direction) {
        int newColumn = column + direction.getColumnStep();
        int newRow = row + direction.getRowStep();
        if (!isInside(newColumn, newRow)) {
            return null;
        }
        return new Position(newColumn, newRow);
    }

    public boolean isDark() {
        return (column + row) % 2 == 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position other = (Position) o;
        return column == other.column && row == other.row;
    }

    @Override
    public int hashCode() {
        return Objects.hash(column, row);
    }

    @Override
    public String toString() {
        return "" + (char) ('A' + column) + (row + 1);
    }
}
