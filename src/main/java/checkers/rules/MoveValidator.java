package checkers.rules;

import checkers.model.Board;

/**
 * Strategy for checking whether a move is legal on a given board.
 * Each rule (simple move, capture, later king moves and multi-captures)
 * is a separate implementation, so new rules can be added without
 * changing the game logic.
 */
public interface MoveValidator {

    /** Checks the move for the piece standing on {@code move.getFrom()}. */
    boolean isValid(Board board, Move move);

    /**
     * Performs the move on the board. Call only after {@link #isValid}
     * returned true; the rule knows its side effects (e.g. removing a captured piece).
     */
    void apply(Board board, Move move);
}
