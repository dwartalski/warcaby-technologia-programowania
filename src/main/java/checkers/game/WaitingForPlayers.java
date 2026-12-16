package checkers.game;

import checkers.model.Color;
import checkers.rules.Move;

public class WaitingForPlayers implements GameState {

    @Override
    public void start(Game game) {
        game.setState(new WhiteTurn());
    }

    @Override
    public void makeMove(Game game, Color player, Move move) {
        throw new GameException("Game has not started yet");
    }

    @Override
    public Color getTurn() {
        return null;
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
