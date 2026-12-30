package checkers.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void movePieceChangesField() {
        Board board = new BoardFactory().createStartBoard();
        board.movePiece(Position.parse("A3"), Position.parse("B4"));
        assertTrue(board.isEmpty(Position.parse("A3")));
        assertEquals(Color.WHITE, board.getPiece(Position.parse("B4")).getColor());
    }

    @Test
    void removePiece() {
        Board board = new BoardFactory().createStartBoard();
        board.removePiece(Position.parse("A1"));
        assertTrue(board.isEmpty(Position.parse("A1")));
        assertEquals(11, board.countPieces(Color.WHITE));
    }

    @Test
    void cannotPutPieceOnLightField() {
        Board board = new BoardFactory().createEmptyBoard();
        assertThrows(IllegalStateException.class,
                () -> board.setPiece(Position.parse("B1"), new Piece(Color.WHITE)));
    }

    @Test
    void printerShowsPieces() {
        String text = new BoardPrinter().print(new BoardFactory().createStartBoard());
        assertTrue(text.startsWith("  A B C D E F G H"));
        assertTrue(text.contains("1 w   w   w   w   1"));
        assertTrue(text.contains("8   b   b   b   b 8"));
    }

    @Test
    void printerShowsKings() {
        Board board = new BoardBuilder().whiteKing("A1").blackKing("H8").build();
        String text = new BoardPrinter().print(board);
        assertTrue(text.contains("1 W "));
        assertTrue(text.contains(" B 8"));
    }
}
