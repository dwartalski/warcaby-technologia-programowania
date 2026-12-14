package checkers.game;

/**
 * Observer notified about game state changes (board updates, turn changes,
 * end of game). Implemented by the server session to broadcast the state
 * to both clients, and later by the GUI.
 */
public interface GameListener {
}
