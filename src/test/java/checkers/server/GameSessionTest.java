package checkers.server;

import checkers.game.Game;
import checkers.model.Board;
import checkers.model.BoardFactory;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.Position;
import checkers.protocol.BoardCodec;
import checkers.rules.CaptureRule;
import checkers.rules.SimpleMoveRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameSessionTest {
    private FakeClient white;
    private FakeClient black;
    private GameSession session;

    static class FakeClient implements PlayerConnection {
        final List<String> received = new ArrayList<>();

        @Override
        public void send(String message) {
            received.add(message);
        }

        String last() {
            return received.get(received.size() - 1);
        }
    }

    @BeforeEach
    void setUp() {
        white = new FakeClient();
        black = new FakeClient();
        session = new GameSession(white, black);
    }

    @Test
    void startWelcomesPlayersAndSendsBoard() {
        session.start();
        String board = "BOARD " + BoardCodec.encode(new BoardFactory().createStartBoard());
        assertEquals(List.of("WELCOME WHITE", board, "YOUR_TURN"), white.received);
        assertEquals(List.of("WELCOME BLACK", board), black.received);
    }

    @Test
    void correctMoveIsBroadcast() {
        session.start();
        white.received.clear();
        black.received.clear();

        session.handle(white, "MOVE A3-B4");

        assertTrue(white.received.get(0).startsWith("BOARD "));
        assertEquals("OK", white.last());
        assertEquals(white.received.get(0), black.received.get(0));
        assertEquals("YOUR_TURN", black.last());
    }

    @Test
    void moveOutOfTurnIsRejected() {
        session.start();
        session.handle(black, "MOVE B6-A5");
        assertEquals("ERROR It is not your turn", black.last());
    }

    @Test
    void illegalMoveIsRejected() {
        session.start();
        session.handle(white, "MOVE A3-A4");
        assertTrue(white.last().startsWith("ERROR "));
    }

    @Test
    void wrongCommandIsRejected() {
        session.start();
        session.handle(white, "HELLO");
        assertEquals("ERROR Unknown command: HELLO", white.last());
        session.handle(white, "MOVE Z1-A2");
        assertTrue(white.last().startsWith("ERROR "));
    }

    @Test
    void capturingLastPieceEndsGame() {
        Board board = new BoardFactory().createEmptyBoard();
        board.setPiece(Position.parse("C3"), new Piece(Color.WHITE));
        board.setPiece(Position.parse("D4"), new Piece(Color.BLACK));
        session = new GameSession(new Game(board, List.of(new SimpleMoveRule(), new CaptureRule())), white, black);
        session.start();

        session.handle(white, "MOVE C3-E5");

        assertTrue(session.isFinished());
        assertTrue(black.received.contains("GAME_OVER WHITE"));
        assertTrue(white.received.contains("GAME_OVER WHITE"));
    }

    @Test
    void opponentWinsWhenPlayerLeaves() {
        session.start();
        session.playerLeft(white);
        assertEquals("GAME_OVER BLACK", black.last());
        assertTrue(session.isFinished());
    }

    @Test
    void movesAfterGameOverAreRejected() {
        session.start();
        session.playerLeft(black);
        session.handle(white, "MOVE A3-B4");
        assertEquals("ERROR Game is over", white.last());
    }
}
