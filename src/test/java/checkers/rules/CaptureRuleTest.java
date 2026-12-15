package checkers.rules;

import checkers.model.Board;
import checkers.model.BoardFactory;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaptureRuleTest {
    private final CaptureRule rule = new CaptureRule();
    private Board board;

    @BeforeEach
    void setUp() {
        board = new BoardFactory().createEmptyBoard();
    }

    private void put(String position, Color color) {
        board.setPiece(Position.parse(position), new Piece(color));
    }

    @Test
    void capturesForward() {
        put("C3", Color.WHITE);
        put("D4", Color.BLACK);
        assertTrue(rule.isValid(board, Move.parse("C3-E5")));
    }

    @Test
    void capturesBackward() {
        put("E5", Color.WHITE);
        put("D4", Color.BLACK);
        assertTrue(rule.isValid(board, Move.parse("E5-C3")));
    }

    @Test
    void blackCaptures() {
        put("E5", Color.BLACK);
        put("D4", Color.WHITE);
        assertTrue(rule.isValid(board, Move.parse("E5-C3")));
    }

    @Test
    void applyRemovesCapturedPiece() {
        put("C3", Color.WHITE);
        put("D4", Color.BLACK);
        rule.apply(board, Move.parse("C3-E5"));
        assertTrue(board.isEmpty(Position.parse("C3")));
        assertTrue(board.isEmpty(Position.parse("D4")));
        assertEquals(Color.WHITE, board.getPiece(Position.parse("E5")).getColor());
        assertEquals(0, board.countPieces(Color.BLACK));
    }

    @Test
    void cannotCaptureOwnPiece() {
        put("C3", Color.WHITE);
        put("D4", Color.WHITE);
        assertFalse(rule.isValid(board, Move.parse("C3-E5")));
    }

    @Test
    void cannotJumpOverEmptyField() {
        put("C3", Color.WHITE);
        assertFalse(rule.isValid(board, Move.parse("C3-E5")));
    }

    @Test
    void cannotLandOnOccupiedField() {
        put("C3", Color.WHITE);
        put("D4", Color.BLACK);
        put("E5", Color.BLACK);
        assertFalse(rule.isValid(board, Move.parse("C3-E5")));
    }

    @Test
    void cannotJumpTooFar() {
        put("C3", Color.WHITE);
        put("D4", Color.BLACK);
        assertFalse(rule.isValid(board, Move.parse("C3-F6")));
        assertFalse(rule.isValid(board, Move.parse("C3-D4")));
    }

    @Test
    void cannotCaptureFromEmptyField() {
        put("D4", Color.BLACK);
        assertFalse(rule.isValid(board, Move.parse("C3-E5")));
    }
}
