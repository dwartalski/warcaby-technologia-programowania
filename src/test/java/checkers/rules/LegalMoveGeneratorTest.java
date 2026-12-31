package checkers.rules;

import checkers.model.Board;
import checkers.model.BoardBuilder;
import checkers.model.BoardFactory;
import checkers.model.Color;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class LegalMoveGeneratorTest {
    private final MoveGenerator generator = new LegalMoveGenerator();

    @Test
    void whiteHasSevenMovesAtStart() {
        Board board = new BoardFactory().createStartBoard();
        List<String> moves = generator.legalMoves(board, Color.WHITE).stream().map(Move::toString).toList();
        assertEquals(List.of("A3-B4", "C3-B4", "C3-D4", "E3-D4", "E3-F4", "G3-F4", "G3-H4"), moves);
    }

    @Test
    void blackHasSevenMovesAtStart() {
        Board board = new BoardFactory().createStartBoard();
        assertEquals(7, generator.legalMoves(board, Color.BLACK).size());
    }

    @Test
    void captureIsForced() {
        Board board = new BoardBuilder().white("C3").white("G3").black("D4").build();
        assertEquals(List.of(Move.parse("C3-E5")), generator.legalMoves(board, Color.WHITE));
    }

    @Test
    void onlyCaptureTakingMostPiecesIsAllowed() {
        Board board = new BoardBuilder()
                .white("A1").black("B2").black("D4")
                .white("H2").black("G3")
                .build();
        assertEquals(List.of(Move.parse("A1-C3-E5")), generator.legalMoves(board, Color.WHITE));
    }

    @Test
    void kingMustLandWhereItCanCaptureAgain() {
        Board board = new BoardBuilder().whiteKing("A1").black("C3").black("F4").build();
        Set<Move> moves = new HashSet<>(generator.legalMoves(board, Color.WHITE));
        assertEquals(Set.of(Move.parse("A1-E5-G3"), Move.parse("A1-E5-H2")), moves);
    }

    @Test
    void blockedPlayerHasNoMoves() {
        Board board = new BoardBuilder().white("A1").black("B2").black("C3").build();
        assertTrue(generator.legalMoves(board, Color.WHITE).isEmpty());
    }
}
