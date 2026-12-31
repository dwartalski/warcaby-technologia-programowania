package checkers.game;

import checkers.model.Board;
import checkers.model.BoardBuilder;
import checkers.model.BoardFactory;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.Position;
import checkers.rules.Move;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private Game game;
    private TestListener listener;

    static class TestListener implements GameListener {
        List<Color> turns = new ArrayList<>();
        int boardChanges = 0;
        Color winner;

        @Override
        public void onBoardChanged(Board board) {
            boardChanges++;
        }

        @Override
        public void onTurnChanged(Color turn) {
            turns.add(turn);
        }

        @Override
        public void onGameOver(Color winner) {
            this.winner = winner;
        }
    }

    @BeforeEach
    void setUp() {
        game = new Game();
        listener = new TestListener();
        game.addListener(listener);
    }

    @Test
    void cannotMoveBeforeStart() {
        assertThrows(GameException.class, () -> game.makeMove(Color.WHITE, Move.parse("A3-B4")));
        assertFalse(game.isStarted());
    }

    @Test
    void whiteStarts() {
        game.start();
        assertEquals(Color.WHITE, game.getTurn());
        assertEquals(List.of(Color.WHITE), listener.turns);
    }

    @Test
    void cannotStartTwice() {
        game.start();
        assertThrows(GameException.class, () -> game.start());
    }

    @Test
    void turnsChange() {
        game.start();
        game.makeMove(Color.WHITE, Move.parse("A3-B4"));
        assertEquals(Color.BLACK, game.getTurn());
        game.makeMove(Color.BLACK, Move.parse("B6-A5"));
        assertEquals(Color.WHITE, game.getTurn());
        assertEquals(List.of(Color.WHITE, Color.BLACK, Color.WHITE), listener.turns);
        assertEquals(2, listener.boardChanges);
    }

    @Test
    void blackCannotMoveFirst() {
        game.start();
        GameException e = assertThrows(GameException.class,
                () -> game.makeMove(Color.BLACK, Move.parse("B6-A5")));
        assertEquals("It is not your turn", e.getMessage());
        assertEquals(Color.WHITE, game.getTurn());
    }

    @Test
    void cannotMoveOpponentPiece() {
        game.start();
        assertThrows(GameException.class, () -> game.makeMove(Color.WHITE, Move.parse("B6-A5")));
    }

    @Test
    void cannotMoveFromEmptyField() {
        game.start();
        assertThrows(GameException.class, () -> game.makeMove(Color.WHITE, Move.parse("B4-C5")));
    }

    @Test
    void wrongMoveDoesNotChangeTurn() {
        game.start();
        assertThrows(GameException.class, () -> game.makeMove(Color.WHITE, Move.parse("A3-A4")));
        assertEquals(Color.WHITE, game.getTurn());
        assertEquals(0, listener.boardChanges);
    }

    @Test
    void captureLastPieceEndsGame() {
        Board board = new BoardFactory().createEmptyBoard();
        board.setPiece(Position.parse("C3"), new Piece(Color.WHITE));
        board.setPiece(Position.parse("D4"), new Piece(Color.BLACK));
        Game small = new Game(board);
        small.addListener(listener);
        small.start();
        small.makeMove(Color.WHITE, Move.parse("C3-E5"));
        assertTrue(small.isFinished());
        assertEquals(Color.WHITE, small.getWinner());
        assertEquals(Color.WHITE, listener.winner);
    }

    @Test
    void simpleMoveIsRejectedWhenCaptureIsPossible() {
        Game small = new Game(new BoardBuilder().white("C3").white("G3").black("D4").black("A7").build());
        small.start();
        GameException e = assertThrows(GameException.class,
                () -> small.makeMove(Color.WHITE, Move.parse("G3-H4")));
        assertEquals("Move G3-H4 is not allowed", e.getMessage());
        small.makeMove(Color.WHITE, Move.parse("C3-E5"));
        assertEquals(Color.BLACK, small.getTurn());
    }

    @Test
    void multiCaptureIsMadeInOneTurn() {
        Game small = new Game(new BoardBuilder().white("C3").black("D4").black("F6").black("A7").build());
        small.start();
        small.makeMove(Color.WHITE, Move.parse("C3-E5-G7"));
        assertEquals(1, small.getBoard().countPieces(Color.BLACK));
        assertEquals(Color.BLACK, small.getTurn());
    }

    @Test
    void cannotMoveAfterGameOver() {
        game.start();
        game.finish(Color.BLACK);
        assertTrue(game.isFinished());
        assertThrows(GameException.class, () -> game.makeMove(Color.WHITE, Move.parse("A3-B4")));
    }
}
