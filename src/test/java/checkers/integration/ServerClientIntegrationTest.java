package checkers.integration;

import checkers.client.ClientController;
import checkers.client.ClientModel;
import checkers.client.GameView;
import checkers.client.ServerConnection;
import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Position;
import checkers.server.CheckersServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/** Real server on a free port with two real clients talking over TCP. */
class ServerClientIntegrationTest {
    private static final long TIMEOUT_SECONDS = 5;

    private CheckersServer server;
    private Player first;
    private Player second;

    /** One connected client: controller, model and a view that records what it showed. */
    static class Player implements GameView {
        final BlockingQueue<String> events = new LinkedBlockingQueue<>();
        final ClientModel model = new ClientModel();
        final ServerConnection connection;
        final ClientController controller;
        volatile Board board;

        Player(int port) throws IOException {
            connection = new ServerConnection("localhost", port);
            controller = new ClientController(model, this, connection);
            connection.startListening(controller);
        }

        void type(String line) {
            controller.handleInput(line);
        }

        /** Waits for the given event, skipping the ones before it. */
        void expect(String expected) throws InterruptedException {
            while (true) {
                String event = events.poll(TIMEOUT_SECONDS, TimeUnit.SECONDS);
                assertNotNull(event, "Timed out waiting for: " + expected);
                if (event.equals(expected)) {
                    return;
                }
            }
        }

        @Override
        public void showWelcome(Color color) {
            events.add("welcome " + color);
        }

        @Override
        public void showBoard(Board board) {
            this.board = board;
            events.add("board");
        }

        @Override
        public void showYourTurn() {
            events.add("turn");
        }

        @Override
        public void showMoveAccepted() {
            events.add("ok");
        }

        @Override
        public void showError(String reason) {
            events.add("error " + reason);
        }

        @Override
        public void showGameOver(boolean won) {
            events.add(won ? "won" : "lost");
        }

        @Override
        public void showMessage(String message) {
            events.add(message);
        }
    }

    @BeforeEach
    void startServer() throws IOException {
        server = new CheckersServer(0);
        Thread thread = new Thread(() -> {
            try {
                server.start();
            } catch (IOException e) {
                // accept() fails once stop() closes the socket: that ends the server loop
            }
        }, "test-server");
        thread.setDaemon(true);
        thread.start();
    }

    @AfterEach
    void stopServer() throws IOException {
        if (first != null) {
            first.connection.close();
        }
        if (second != null) {
            second.connection.close();
        }
        server.stop();
    }

    @Test
    void twoClientsPlayAFewMoves() throws Exception {
        first = new Player(server.getPort());
        second = new Player(server.getPort());
        first.expect("welcome WHITE");
        second.expect("welcome BLACK");
        Player white = first;
        Player black = second;

        white.expect("turn");
        black.expect("board");

        white.type("A3-A4");
        white.expect("error Move A3-A4 is not allowed");

        white.type("a3-b4");
        white.expect("ok");
        black.expect("turn");
        assertTrue(black.board.isEmpty(Position.parse("A3")));
        assertEquals(Color.WHITE, black.board.getPiece(Position.parse("B4")).getColor());

        black.type("D6-C5");
        black.expect("ok");
        white.expect("turn");

        white.type("B4-D6");
        white.expect("ok");
        black.expect("turn");
        assertEquals(11, black.board.countPieces(Color.BLACK));
        assertEquals(12, black.board.countPieces(Color.WHITE));
        assertTrue(black.board.isEmpty(Position.parse("C5")));
    }

    @Test
    void opponentWinsWhenPlayerDisconnects() throws Exception {
        first = new Player(server.getPort());
        second = new Player(server.getPort());
        first.expect("turn");
        second.expect("board");

        first.type("exit");
        second.expect("won");
    }
}
