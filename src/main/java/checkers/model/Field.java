package checkers.model;

public class Field {
    private final Position position;
    private Piece piece;

    public Field(Position position) {
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isDark() {
        return position.isDark();
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        if (piece != null && !isDark()) {
            throw new IllegalStateException("Piece can be only on dark field");
        }
        this.piece = piece;
    }

    public boolean isEmpty() {
        return piece == null;
    }
}
