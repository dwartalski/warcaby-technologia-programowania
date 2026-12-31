package checkers.rules;

import checkers.model.Board;
import checkers.model.BoardBuilder;
import checkers.model.Position;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ManMovesTest {
    private final ManMoves man = new ManMoves();

    private static List<Move> moves(String... moves) {
        return Arrays.stream(moves).map(Move::parse).toList();
    }

    @Test
    void whiteManMovesOneFieldUp() {
        Board board = new BoardBuilder().white("C3").build();
        assertEquals(moves("C3-B4", "C3-D4"), man.moves(board, Position.parse("C3")));
    }

    @Test
    void blackManMovesOneFieldDown() {
        Board board = new BoardBuilder().black("D6").build();
        assertEquals(moves("D6-C5", "D6-E5"), man.moves(board, Position.parse("D6")));
    }

    @Test
    void blockedManHasNoMoves() {
        Board board = new BoardBuilder().white("C3").black("B4").white("D4").build();
        assertTrue(man.moves(board, Position.parse("C3")).isEmpty());
    }

    @Test
    void capturesBackward() {
        Board board = new BoardBuilder().white("E5").black("D4").build();
        assertEquals(moves("E5-C3"), man.captures(board, Position.parse("E5")));
    }

    @Test
    void doesNotCaptureFromDistance() {
        Board board = new BoardBuilder().white("C3").black("E5").build();
        assertTrue(man.captures(board, Position.parse("C3")).isEmpty());
    }

    @Test
    void cannotCaptureWhenFieldBehindIsTaken() {
        Board board = new BoardBuilder().white("C3").black("D4").black("E5").build();
        assertTrue(man.captures(board, Position.parse("C3")).isEmpty());
    }

    @Test
    void multiCaptureIsOneMove() {
        Board board = new BoardBuilder().white("C3").black("D4").black("F6").build();
        assertEquals(moves("C3-E5-G7"), man.captures(board, Position.parse("C3")));
    }

    @Test
    void cannotJumpTheSamePieceTwice() {
        // the man goes round in a square and comes back to C3, where D4 and D2
        // are still on the board but already captured
        Board board = new BoardBuilder()
                .white("C3").black("D4").black("F4").black("F2").black("D2").build();
        Set<Move> captures = new HashSet<>(man.captures(board, Position.parse("C3")));
        assertEquals(Set.of(Move.parse("C3-E5-G3-E1-C3"), Move.parse("C3-E1-G3-E5-C3")), captures);
    }
}
