package checkers.game;

import checkers.model.Color;
import checkers.rules.Move;

public abstract class PlayerTurn implements GameState {

    @Override
    public void start(Game game) {
        throw new GameException("Game has already started");
    }

    @Override
    public void makeMove(Game game, Color player, Move move) {
        if (player != getTurn()) {
            throw new GameException("It is not your turn");
        }
        game.doMove(player, move);
        if (game.getBoard().countPieces(player.opposite()) == 0) {
            game.finish(player);
        } else {
            game.setState(nextTurn());
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    protected abstract GameState nextTurn();
}
