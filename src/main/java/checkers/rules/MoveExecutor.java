package checkers.rules;

import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Performs a legal move on the board. Captured pieces are taken off only
 * after the whole sequence (rule 5) and a man becomes a king only if the
 * move ends on the last row (rule 7).
 */
public class MoveExecutor {

    /**
     * Call only with a move from {@link MoveGenerator#legalMoves}.
     *
     * @return number of captured pieces
     */
    public int execute(Board board, Move move) {
        Piece piece = board.removePiece(move.getFrom());
        List<Position> path = move.getPath();
        List<Position> captured = new ArrayList<>();
        for (int i = 1; i < path.size(); i++) {
            captured.addAll(piecesBetween(board, path.get(i - 1), path.get(i)));
        }
        for (Position position : captured) {
            board.removePiece(position);
        }
        if (!piece.isKing() && move.getTo().getRow() == lastRow(piece.getColor())) {
            piece = piece.promote();
        }
        board.setPiece(move.getTo(), piece);
        return captured.size();
    }

    private static List<Position> piecesBetween(Board board, Position from, Position to) {
        int columnStep = Integer.signum(to.getColumn() - from.getColumn());
        int rowStep = Integer.signum(to.getRow() - from.getRow());
        List<Position> pieces = new ArrayList<>();
        Position field = new Position(from.getColumn() + columnStep, from.getRow() + rowStep);
        while (!field.equals(to)) {
            if (!board.isEmpty(field)) {
                pieces.add(field);
            }
            field = new Position(field.getColumn() + columnStep, field.getRow() + rowStep);
        }
        return pieces;
    }

    private static int lastRow(Color color) {
        return color == Color.WHITE ? Board.SIZE - 1 : 0;
    }
}
