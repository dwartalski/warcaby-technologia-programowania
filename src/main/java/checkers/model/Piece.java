package checkers.model;

public class Piece {
    private final Color color;

    public Piece(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public char getSymbol() {
        return color == Color.WHITE ? 'w' : 'b';
    }
}
