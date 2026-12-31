package checkers.rules;

import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.PieceKind;
import checkers.model.Position;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Asks the strategy of each piece for its moves and applies rule 6:
 * capture is forced and only the longest captures stay.
 */
public class LegalMoveGenerator implements MoveGenerator {
    private final Map<PieceKind, PieceMoves> strategies = new EnumMap<>(PieceKind.class);

    public LegalMoveGenerator() {
        strategies.put(PieceKind.MAN, new ManMoves());
        strategies.put(PieceKind.KING, new KingMoves());
    }

    @Override
    public List<Move> legalMoves(Board board, Color color) {
        List<Move> captures = new ArrayList<>();
        List<Move> moves = new ArrayList<>();
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                Position position = new Position(col, row);
                Piece piece = board.getPiece(position);
                if (piece == null || piece.getColor() != color) {
                    continue;
                }
                PieceMoves strategy = strategies.get(piece.getKind());
                captures.addAll(strategy.captures(board, position));
                moves.addAll(strategy.moves(board, position));
            }
        }
        return captures.isEmpty() ? moves : longest(captures);
    }

    /** Every jump captures one piece, so the longest path takes the most pieces. */
    private static List<Move> longest(List<Move> captures) {
        int max = 0;
        for (Move capture : captures) {
            max = Math.max(max, capture.getPath().size());
        }
        List<Move> result = new ArrayList<>();
        for (Move capture : captures) {
            if (capture.getPath().size() == max) {
                result.add(capture);
            }
        }
        return result;
    }
}
