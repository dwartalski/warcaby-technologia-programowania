package checkers.rules;

import checkers.model.Board;
import checkers.model.Color;

import java.util.List;

/**
 * Finds all legal moves of one player. If any capture is possible only
 * captures are returned, and only the ones that take the most pieces.
 */
public interface MoveGenerator {

    List<Move> legalMoves(Board board, Color color);
}
