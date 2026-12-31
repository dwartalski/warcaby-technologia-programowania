package checkers.rules;

import checkers.model.Board;
import checkers.model.BoardBuilder;
import checkers.model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KingMovesTest {
    private final KingMoves king = new KingMoves();

    @Test
    void movesAnyDistanceInAllDirections() {
        Board board = new BoardBuilder().whiteKing("D4").build();
        assertEquals(13, king.moves(board, Position.parse("D4")).size());
    }

    @Test
    void stopsBeforeAnotherPiece() {
        Board board = new BoardBuilder().whiteKing("A1").white("E5").build();
        assertEquals(List.of(Move.parse("A1-B2"), Move.parse("A1-C3"), Move.parse("A1-D4")),
                king.moves(board, Position.parse("A1")));
    }

    @Test
    void capturesFromDistanceAndLandsOnAnyFreeField() {
        Board board = new BoardBuilder().whiteKing("A1").black("D4").build();
        assertEquals(List.of(Move.parse("A1-E5"), Move.parse("A1-F6"), Move.parse("A1-G7"), Move.parse("A1-H8")),
                king.captures(board, Position.parse("A1")));
    }

    @Test
    void cannotJumpTwoPiecesStandingTogether() {
        Board board = new BoardBuilder().whiteKing("A1").black("D4").black("E5").build();
        assertTrue(king.captures(board, Position.parse("A1")).isEmpty());
    }

    @Test
    void cannotCaptureBehindOwnPiece() {
        Board board = new BoardBuilder().whiteKing("A1").white("C3").black("E5").build();
        assertTrue(king.captures(board, Position.parse("A1")).isEmpty());
    }

    @Test
    void continuesCaptureFromLandingField() {
        Board board = new BoardBuilder().whiteKing("A1").black("C3").black("F4").build();
        List<Move> captures = king.captures(board, Position.parse("A1"));
        assertTrue(captures.contains(Move.parse("A1-E5-G3")));
        assertTrue(captures.contains(Move.parse("A1-E5-H2")));
        assertFalse(captures.contains(Move.parse("A1-E5")));
    }
}
