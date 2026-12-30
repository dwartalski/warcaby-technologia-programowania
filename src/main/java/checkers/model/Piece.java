package checkers.model;

import java.util.Objects;

public final class Piece {
    private final Color color;
    private final PieceKind kind;

    public Piece(Color color) {
        this(color, PieceKind.MAN);
    }

    public Piece(Color color, PieceKind kind) {
        this.color = color;
        this.kind = kind;
    }

    public Color getColor() {
        return color;
    }

    public PieceKind getKind() {
        return kind;
    }

    public boolean isKing() {
        return kind == PieceKind.KING;
    }

    public Piece promote() {
        return new Piece(color, PieceKind.KING);
    }

    public char getSymbol() {
        char symbol = color == Color.WHITE ? 'w' : 'b';
        return isKing() ? Character.toUpperCase(symbol) : symbol;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Piece)) return false;
        Piece other = (Piece) o;
        return color == other.color && kind == other.kind;
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, kind);
    }
}
