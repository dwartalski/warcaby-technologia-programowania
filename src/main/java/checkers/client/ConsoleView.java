package checkers.client;

import checkers.model.Board;
import checkers.model.BoardPrinter;
import checkers.model.Color;

public class ConsoleView implements GameView {
    private final BoardPrinter printer = new BoardPrinter();

    @Override
    public void showWelcome(Color color) {
        char symbol = color == Color.WHITE ? 'w' : 'b';
        System.out.println("You play " + color + " (" + symbol + ")");
    }

    @Override
    public void showBoard(Board board) {
        System.out.println();
        System.out.print(printer.print(board));
    }

    @Override
    public void showYourTurn() {
        System.out.println("Your turn. Type your move (for example A3-B4):");
    }

    @Override
    public void showMoveAccepted() {
        System.out.println("Move accepted, wait for the opponent");
    }

    @Override
    public void showError(String reason) {
        System.out.println("Error: " + reason);
    }

    @Override
    public void showGameOver(boolean won) {
        System.out.println(won ? "Game over. You won!" : "Game over. You lost.");
        System.out.println("Type exit to close the program");
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
}
