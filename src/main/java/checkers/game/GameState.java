package checkers.game;

import checkers.model.Color;
import checkers.rules.Move;

public interface GameState {

    void start(Game game);

    void makeMove(Game game, Color player, Move move);

    Color getTurn();

    boolean isFinished();
}
