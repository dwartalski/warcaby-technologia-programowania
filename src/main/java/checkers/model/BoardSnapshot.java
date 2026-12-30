package checkers.model;

import java.util.Arrays;

public final class BoardSnapshot {
    private final Piece[] pieces;

    BoardSnapshot(Piece[] pieces) {
        this.pieces = pieces.clone();
    }

    Piece getPiece(int column, int row) {
        return pieces[row * Board.SIZE + column];
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BoardSnapshot)) return false;
        return Arrays.equals(pieces, ((BoardSnapshot) o).pieces);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(pieces);
    }
}
