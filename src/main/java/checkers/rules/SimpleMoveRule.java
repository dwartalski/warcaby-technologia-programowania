package checkers.rules;

import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Piece;

/** Rule 3: a man moves one field diagonally forward onto a free dark field. */
public class SimpleMoveRule implements MoveValidator {

    @Override
    public boolean isValid(Board board, Move move) {
        Piece piece = board.getPiece(move.getFrom());
        if (piece == null || !board.isEmpty(move.getTo())) {
            return false;
        }
        return Math.abs(move.columnDelta()) == 1
                && move.rowDelta() == forward(piece.getColor());
    }

    @Override
    public void apply(Board board, Move move) {
        board.movePiece(move.getFrom(), move.getTo());
    }

    /** White starts on rows 1-3 and moves up, black moves down. */
    static int forward(Color color) {
        return color == Color.WHITE ? 1 : -1;
    }
}
