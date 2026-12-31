package checkers.rules;

import checkers.model.Board;
import checkers.model.BoardBuilder;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.PieceKind;
import checkers.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveExecutorTest {
    private final MoveExecutor executor = new MoveExecutor();

    private static Piece at(Board board, String position) {
        return board.getPiece(Position.parse(position));
    }

    @Test
    void simpleMoveMovesThePiece() {
        Board board = new BoardBuilder().white("C3").build();
        assertEquals(0, executor.execute(board, Move.parse("C3-D4")));
        assertNull(at(board, "C3"));
        assertEquals(new Piece(Color.WHITE), at(board, "D4"));
    }

    @Test
    void multiCaptureRemovesAllJumpedPieces() {
        Board board = new BoardBuilder().white("C3").black("D4").black("F6").build();
        assertEquals(2, executor.execute(board, Move.parse("C3-E5-G7")));
        assertNull(at(board, "D4"));
        assertNull(at(board, "F6"));
        assertNull(at(board, "E5"));
        assertEquals(new Piece(Color.WHITE), at(board, "G7"));
    }

    @Test
    void kingLongCaptureRemovesJumpedPiece() {
        Board board = new BoardBuilder().whiteKing("A1").black("D4").build();
        assertEquals(1, executor.execute(board, Move.parse("A1-G7")));
        assertNull(at(board, "D4"));
        assertEquals(new Piece(Color.WHITE, PieceKind.KING), at(board, "G7"));
    }

    @Test
    void whiteManBecomesKingOnLastRow() {
        Board board = new BoardBuilder().white("G7").build();
        executor.execute(board, Move.parse("G7-H8"));
        assertTrue(at(board, "H8").isKing());
    }

    @Test
    void blackManBecomesKingOnFirstRow() {
        Board board = new BoardBuilder().black("B2").build();
        executor.execute(board, Move.parse("B2-A1"));
        assertTrue(at(board, "A1").isKing());
    }

    @Test
    void captureEndingOnLastRowPromotes() {
        Board board = new BoardBuilder().white("B6").black("C7").build();
        executor.execute(board, Move.parse("B6-D8"));
        assertTrue(at(board, "D8").isKing());
    }

    @Test
    void passingLastRowDuringCaptureDoesNotPromote() {
        Board board = new BoardBuilder().white("B6").black("C7").black("E7").build();
        executor.execute(board, Move.parse("B6-D8-F6"));
        assertNull(at(board, "D8"));
        assertFalse(at(board, "F6").isKing());
    }
}
