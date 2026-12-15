package checkers.rules;

import checkers.model.Board;
import checkers.model.BoardFactory;
import checkers.model.Color;
import checkers.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleMoveRuleTest {
    private final SimpleMoveRule rule = new SimpleMoveRule();
    private Board board;

    @BeforeEach
    void setUp() {
        board = new BoardFactory().createStartBoard();
    }

    @Test
    void whiteMovesForward() {
        assertTrue(rule.isValid(board, Move.parse("A3-B4")));
        assertTrue(rule.isValid(board, Move.parse("C3-B4")));
    }

    @Test
    void blackMovesForward() {
        assertTrue(rule.isValid(board, Move.parse("B6-A5")));
        assertTrue(rule.isValid(board, Move.parse("B6-C5")));
    }

    @Test
    void cannotMoveBackward() {
        board.movePiece(Position.parse("C3"), Position.parse("D4"));
        assertFalse(rule.isValid(board, Move.parse("D4-C3")));
    }

    @Test
    void cannotMoveOntoOccupiedField() {
        assertFalse(rule.isValid(board, Move.parse("B2-C3")));
    }

    @Test
    void cannotMoveStraightOrTooFar() {
        board.movePiece(Position.parse("C3"), Position.parse("D4"));
        assertFalse(rule.isValid(board, Move.parse("D4-D5")));
        assertFalse(rule.isValid(board, Move.parse("A3-C5")));
    }

    @Test
    void cannotMoveFromEmptyField() {
        assertFalse(rule.isValid(board, Move.parse("B4-C5")));
    }

    @Test
    void applyMovesPiece() {
        rule.apply(board, Move.parse("A3-B4"));
        assertTrue(board.isEmpty(Position.parse("A3")));
        assertEquals(Color.WHITE, board.getPiece(Position.parse("B4")).getColor());
    }
}
