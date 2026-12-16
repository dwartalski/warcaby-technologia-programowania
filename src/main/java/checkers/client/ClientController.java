package checkers.client;

import checkers.model.Color;
import checkers.protocol.BoardCodec;
import checkers.protocol.Protocol;

public class ClientController implements MessageListener {
    private final ClientModel model;
    private final GameView view;
    private final Connection connection;
    private boolean closed;

    public ClientController(ClientModel model, GameView view, Connection connection) {
        this.model = model;
        this.view = view;
        this.connection = connection;
    }

    @Override
    public void onMessage(String message) {
        String[] parts = message.trim().split(" ", 2);
        String type = parts[0];
        String value = parts.length > 1 ? parts[1] : "";
        try {
            switch (type) {
                case Protocol.WELCOME:
                    model.setMyColor(Color.valueOf(value));
                    view.showWelcome(model.getMyColor());
                    break;
                case Protocol.BOARD:
                    model.setBoard(BoardCodec.decode(value));
                    view.showBoard(model.getBoard());
                    break;
                case Protocol.YOUR_TURN:
                    model.setMyTurn(true);
                    view.showYourTurn();
                    break;
                case Protocol.OK:
                    model.setMyTurn(false);
                    view.showMoveAccepted();
                    break;
                case Protocol.ERROR:
                    view.showError(value);
                    break;
                case Protocol.GAME_OVER:
                    model.setFinished(true);
                    model.setMyTurn(false);
                    view.showGameOver(Color.valueOf(value) == model.getMyColor());
                    break;
                default:
                    view.showMessage("Unknown message from server: " + message);
            }
        } catch (IllegalArgumentException e) {
            view.showMessage("Wrong message from server: " + message);
        }
    }

    @Override
    public void onDisconnected() {
        if (!closed) {
            view.showMessage("Disconnected from server");
        }
    }

    public boolean handleInput(String line) {
        String text = line.trim();
        if (text.isEmpty()) {
            return true;
        }
        if (text.equalsIgnoreCase("exit")) {
            closed = true;
            connection.close();
            return false;
        }
        if (model.isFinished()) {
            view.showMessage("Game is over, type exit");
            return true;
        }
        if (!model.isMyTurn()) {
            view.showMessage("Wait for your turn");
            return true;
        }
        connection.send(Protocol.MOVE + " " + text.toUpperCase());
        return true;
    }
}
