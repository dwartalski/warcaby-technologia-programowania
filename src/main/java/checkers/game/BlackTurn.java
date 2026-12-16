package checkers.game;

import checkers.model.Color;

public class BlackTurn extends PlayerTurn {

    @Override
    public Color getTurn() {
        return Color.BLACK;
    }

    @Override
    protected GameState nextTurn() {
        return new WhiteTurn();
    }
}
