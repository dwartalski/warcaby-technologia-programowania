package checkers.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PieceTest {

    @Test
    void newPieceIsMan() {
        Piece piece = new Piece(Color.WHITE);
        assertEquals(PieceKind.MAN, piece.getKind());
        assertFalse(piece.isKing());
    }

    @Test
    void promoteGivesNewKing() {
        Piece man = new Piece(Color.BLACK);
        Piece king = man.promote();
        assertTrue(king.isKing());
        assertEquals(Color.BLACK, king.getColor());
        assertFalse(man.isKing());
    }

    @Test
    void symbols() {
        assertEquals('w', new Piece(Color.WHITE).getSymbol());
        assertEquals('b', new Piece(Color.BLACK).getSymbol());
        assertEquals('W', new Piece(Color.WHITE, PieceKind.KING).getSymbol());
        assertEquals('B', new Piece(Color.BLACK, PieceKind.KING).getSymbol());
    }

    @Test
    void equality() {
        assertEquals(new Piece(Color.WHITE), new Piece(Color.WHITE));
        assertNotEquals(new Piece(Color.WHITE), new Piece(Color.WHITE).promote());
        assertNotEquals(new Piece(Color.WHITE), new Piece(Color.BLACK));
    }
}
