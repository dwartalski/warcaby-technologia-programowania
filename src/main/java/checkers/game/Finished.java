package checkers.game;

import checkers.model.Color;
import checkers.rules.Move;

public class Finished implements GameState {
    private final Color winner;

    public Finished(Color winner) {
        this.winner = winner;
    }

    public Color getWinner() {
        return winner;
    }

    @Override
    public void start(Game game) {
        throw new GameException("Game is over");
    }

    @Override
    public void makeMove(Game game, Color player, Move move) {
        throw new GameException("Game is over");
    }

    @Override
    public Color getTurn() {
        return null;
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
