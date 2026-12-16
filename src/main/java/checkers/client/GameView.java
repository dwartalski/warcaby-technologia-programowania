package checkers.client;

import checkers.model.Board;
import checkers.model.Color;

public interface GameView {

    void showWelcome(Color color);

    void showBoard(Board board);

    void showYourTurn();

    void showMoveAccepted();

    void showError(String reason);

    void showGameOver(boolean won);

    void showMessage(String message);
}
