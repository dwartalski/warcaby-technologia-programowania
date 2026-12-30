package checkers.protocol;

import checkers.model.Board;
import checkers.model.BoardBuilder;
import checkers.model.BoardFactory;
import checkers.model.Color;
import checkers.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardCodecTest {

    @Test
    void encodesStartBoard() {
        String text = BoardCodec.encode(new BoardFactory().createStartBoard());
        assertEquals(64, text.length());
        assertEquals("w.w.w.w.", text.substring(0, 8));
        assertEquals("........", text.substring(24, 32));
        assertEquals(".b.b.b.b", text.substring(56, 64));
    }

    @Test
    void decodeGivesSameBoard() {
        Board board = new BoardFactory().createStartBoard();
        board.movePiece(Position.parse("C3"), Position.parse("D4"));
        Board decoded = BoardCodec.decode(BoardCodec.encode(board));
        assertEquals(BoardCodec.encode(board), BoardCodec.encode(decoded));
        assertEquals(Color.WHITE, decoded.getPiece(Position.parse("D4")).getColor());
        assertTrue(decoded.isEmpty(Position.parse("C3")));
    }

    @Test
    void wrongTextThrows() {
        assertThrows(IllegalArgumentException.class, () -> BoardCodec.decode("w.w"));
        assertThrows(IllegalArgumentException.class, () -> BoardCodec.decode(null));
        assertThrows(IllegalArgumentException.class, () -> BoardCodec.decode("x" + ".".repeat(63)));
    }

    @Test
    void messages() {
        assertEquals("WELCOME BLACK", Protocol.welcome(Color.BLACK));
        assertEquals("ERROR It is not your turn", Protocol.error("It is not your turn"));
        assertEquals("GAME_OVER WHITE", Protocol.gameOver(Color.WHITE));
        assertTrue(Protocol.board(new BoardFactory().createStartBoard()).startsWith("BOARD w.w."));
    }

    @Test
    void encodesAndDecodesKings() {
        Board board = new BoardBuilder().whiteKing("A1").blackKing("H8").white("C3").build();
        String text = BoardCodec.encode(board);
        assertEquals('W', text.charAt(0));
        assertEquals('B', text.charAt(63));
        Board decoded = BoardCodec.decode(text);
        assertTrue(decoded.getPiece(Position.parse("A1")).isKing());
        assertTrue(decoded.getPiece(Position.parse("H8")).isKing());
        assertFalse(decoded.getPiece(Position.parse("C3")).isKing());
        assertEquals(board.createSnapshot(), decoded.createSnapshot());
    }
}
