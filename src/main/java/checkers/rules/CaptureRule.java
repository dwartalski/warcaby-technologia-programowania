package checkers.rules;

import checkers.model.Board;
import checkers.model.Piece;
import checkers.model.Position;

/**
 * Rule 4: a man captures an opponent's piece by jumping over it diagonally
 * (forward or backward) onto the free field right behind it.
 */
public class CaptureRule implements MoveValidator {

    @Override
    public boolean isValid(Board board, Move move) {
        Piece piece = board.getPiece(move.getFrom());
        if (piece == null || !board.isEmpty(move.getTo())) {
            return false;
        }
        if (Math.abs(move.columnDelta()) != 2 || Math.abs(move.rowDelta()) != 2) {
            return false;
        }
        Piece captured = board.getPiece(capturedPosition(move));
        return captured != null && captured.getColor() != piece.getColor();
    }

    @Override
    public void apply(Board board, Move move) {
        board.removePiece(capturedPosition(move));
        board.movePiece(move.getFrom(), move.getTo());
    }

    private static Position capturedPosition(Move move) {
        return new Position(
                move.getFrom().getColumn() + move.columnDelta() / 2,
                move.getFrom().getRow() + move.rowDelta() / 2);
    }
}
