package checkers.client;

import checkers.model.Board;
import checkers.model.BoardFactory;
import checkers.model.Color;
import checkers.model.Position;
import checkers.protocol.Protocol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClientControllerTest {
    private ClientModel model;
    private FakeView view;
    private FakeConnection connection;
    private ClientController controller;

    static class FakeConnection implements Connection {
        List<String> sent = new ArrayList<>();
        boolean closed;

        @Override
        public void send(String message) {
            sent.add(message);
        }

        @Override
        public void close() {
            closed = true;
        }
    }

    static class FakeView implements GameView {
        List<String> shown = new ArrayList<>();
        Board board;
        Boolean won;

        @Override
        public void showWelcome(Color color) {
            shown.add("welcome " + color);
        }

        @Override
        public void showBoard(Board board) {
            this.board = board;
            shown.add("board");
        }

        @Override
        public void showYourTurn() {
            shown.add("turn");
        }

        @Override
        public void showMoveAccepted() {
            shown.add("ok");
        }

        @Override
        public void showError(String reason) {
            shown.add("error " + reason);
        }

        @Override
        public void showGameOver(boolean won) {
            this.won = won;
            shown.add("over");
        }

        @Override
        public void showMessage(String message) {
            shown.add(message);
        }
    }

    @BeforeEach
    void setUp() {
        model = new ClientModel();
        view = new FakeView();
        connection = new FakeConnection();
        controller = new ClientController(model, view, connection);
    }

    @Test
    void welcomeSetsColor() {
        controller.onMessage("WELCOME BLACK");
        assertEquals(Color.BLACK, model.getMyColor());
        assertEquals(List.of("welcome BLACK"), view.shown);
    }

    @Test
    void boardMessageIsDecoded() {
        controller.onMessage(Protocol.board(new BoardFactory().createStartBoard()));
        assertNotNull(model.getBoard());
        assertEquals(12, view.board.countPieces(Color.WHITE));
        assertEquals(Color.BLACK, view.board.getPiece(Position.parse("H8")).getColor());
    }

    @Test
    void yourTurnAndOk() {
        controller.onMessage("YOUR_TURN");
        assertTrue(model.isMyTurn());
        controller.onMessage("OK");
        assertFalse(model.isMyTurn());
        assertEquals(List.of("turn", "ok"), view.shown);
    }

    @Test
    void errorShowsReason() {
        controller.onMessage("ERROR It is not your turn");
        assertEquals(List.of("error It is not your turn"), view.shown);
    }

    @Test
    void gameOverWinAndLose() {
        controller.onMessage("WELCOME WHITE");
        controller.onMessage("GAME_OVER WHITE");
        assertTrue(model.isFinished());
        assertTrue(view.won);

        ClientModel other = new ClientModel();
        FakeView otherView = new FakeView();
        ClientController second = new ClientController(other, otherView, connection);
        second.onMessage("WELCOME BLACK");
        second.onMessage("GAME_OVER WHITE");
        assertFalse(otherView.won);
    }

    @Test
    void wrongMessagesDoNotCrash() {
        controller.onMessage("HELLO");
        controller.onMessage("BOARD abc");
        controller.onMessage("WELCOME GREEN");
        assertEquals(3, view.shown.size());
        assertNull(model.getMyColor());
    }

    @Test
    void moveIsSentOnlyInMyTurn() {
        controller.handleInput("a3-b4");
        assertTrue(connection.sent.isEmpty());
        controller.onMessage("YOUR_TURN");
        controller.handleInput("a3-b4");
        assertEquals(List.of("MOVE A3-B4"), connection.sent);
    }

    @Test
    void exitClosesConnection() {
        assertFalse(controller.handleInput("exit"));
        assertTrue(connection.closed);
        controller.onDisconnected();
        assertFalse(view.shown.contains("Disconnected from server"));
    }

    @Test
    void disconnectIsShown() {
        controller.onDisconnected();
        assertTrue(view.shown.contains("Disconnected from server"));
    }
}
