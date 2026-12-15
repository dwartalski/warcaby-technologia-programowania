package checkers.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardFactoryTest {
    private Board board;

    @BeforeEach
    void setUp() {
        board = new BoardFactory().createStartBoard();
    }

    @Test
    void eachPlayerHas12Pieces() {
        assertEquals(12, board.countPieces(Color.WHITE));
        assertEquals(12, board.countPieces(Color.BLACK));
    }

    @Test
    void piecesAreOnlyOnDarkFields() {
        for (int col = 0; col < Board.SIZE; col++) {
            for (int row = 0; row < Board.SIZE; row++) {
                Field field = board.getField(new Position(col, row));
                if (!field.isDark()) {
                    assertTrue(field.isEmpty());
                }
            }
        }
    }

    @Test
    void whiteAtBottomBlackAtTop() {
        assertEquals(Color.WHITE, board.getPiece(Position.parse("A1")).getColor());
        assertEquals(Color.WHITE, board.getPiece(Position.parse("A3")).getColor());
        assertEquals(Color.BLACK, board.getPiece(Position.parse("B6")).getColor());
        assertEquals(Color.BLACK, board.getPiece(Position.parse("H8")).getColor());
    }

    @Test
    void middleRowsAreEmpty() {
        for (int col = 0; col < Board.SIZE; col++) {
            assertTrue(board.isEmpty(new Position(col, 3)));
            assertTrue(board.isEmpty(new Position(col, 4)));
        }
    }

    @Test
    void emptyBoardHasNoPieces() {
        Board empty = new BoardFactory().createEmptyBoard();
        assertEquals(0, empty.countPieces(Color.WHITE));
        assertEquals(0, empty.countPieces(Color.BLACK));
    }
}
