package checkers.rules;

/**
 * Strategy for checking whether a move is legal on a given board.
 * Each rule (simple move, capture, later king moves and multi-captures)
 * is a separate implementation, so new rules can be added without
 * changing the game logic.
 */
public interface MoveValidator {
}
