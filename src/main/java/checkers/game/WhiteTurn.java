package checkers.game;

import checkers.model.Color;

public class WhiteTurn extends PlayerTurn {

    @Override
    public Color getTurn() {
        return Color.WHITE;
    }

    @Override
    protected GameState nextTurn() {
        return new BlackTurn();
    }
}
