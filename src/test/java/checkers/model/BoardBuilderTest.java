package checkers.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardBuilderTest {

    @Test
    void buildsPosition() {
        Board board = new BoardBuilder()
                .white("C3")
                .black("D4")
                .whiteKing("E5")
                .blackKing("F6")
                .build();
        assertEquals(new Piece(Color.WHITE), board.getPiece(Position.parse("C3")));
        assertEquals(new Piece(Color.BLACK), board.getPiece(Position.parse("D4")));
        assertTrue(board.getPiece(Position.parse("E5")).isKing());
        assertTrue(board.getPiece(Position.parse("F6")).isKing());
        assertEquals(2, board.countPieces(Color.WHITE));
        assertEquals(2, board.countPieces(Color.BLACK));
    }

    @Test
    void lightFieldThrows() {
        assertThrows(IllegalStateException.class, () -> new BoardBuilder().white("B1"));
    }
}
