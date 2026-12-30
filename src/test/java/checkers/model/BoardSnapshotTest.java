package checkers.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardSnapshotTest {

    @Test
    void sameBoardsGiveEqualSnapshots() {
        BoardSnapshot first = new BoardFactory().createStartBoard().createSnapshot();
        BoardSnapshot second = new BoardFactory().createStartBoard().createSnapshot();
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentBoardsGiveDifferentSnapshots() {
        Board board = new BoardFactory().createStartBoard();
        BoardSnapshot before = board.createSnapshot();
        board.movePiece(Position.parse("C3"), Position.parse("D4"));
        assertNotEquals(before, board.createSnapshot());
    }

    @Test
    void kingAndManAreDifferent() {
        BoardSnapshot man = new BoardBuilder().white("C3").build().createSnapshot();
        BoardSnapshot king = new BoardBuilder().whiteKing("C3").build().createSnapshot();
        assertNotEquals(man, king);
    }

    @Test
    void snapshotDoesNotChangeWithBoard() {
        Board board = new BoardFactory().createStartBoard();
        BoardSnapshot snapshot = board.createSnapshot();
        board.removePiece(Position.parse("A1"));
        assertEquals(new BoardFactory().createStartBoard().createSnapshot(), snapshot);
    }

    @Test
    void restoreGivesOldBoard() {
        Board board = new BoardFactory().createStartBoard();
        BoardSnapshot snapshot = board.createSnapshot();
        board.movePiece(Position.parse("C3"), Position.parse("D4"));
        board.restore(snapshot);
        assertFalse(board.isEmpty(Position.parse("C3")));
        assertTrue(board.isEmpty(Position.parse("D4")));
        assertEquals(snapshot, board.createSnapshot());
    }
}
