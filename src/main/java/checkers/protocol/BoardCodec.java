package checkers.protocol;

import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.Position;

/**
 * Encodes a board as 64 characters: rows 1 to 8, columns A to H in each row.
 * 'w' is a white piece, 'b' a black piece, '.' an empty field.
 */
public final class BoardCodec {
    private static final char EMPTY = '.';
    private static final int LENGTH = Board.SIZE * Board.SIZE;

    private BoardCodec() {
    }

    public static String encode(Board board) {
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                Piece piece = board.getPiece(new Position(col, row));
                sb.append(piece == null ? EMPTY : piece.getSymbol());
            }
        }
        return sb.toString();
    }

    public static Board decode(String text) {
        if (text == null || text.length() != LENGTH) {
            throw new IllegalArgumentException("Board must have " + LENGTH + " characters");
        }
        Board board = new Board();
        for (int i = 0; i < LENGTH; i++) {
            Position position = new Position(i % Board.SIZE, i / Board.SIZE);
            char c = text.charAt(i);
            if (c == 'w') {
                board.setPiece(position, new Piece(Color.WHITE));
            } else if (c == 'b') {
                board.setPiece(position, new Piece(Color.BLACK));
            } else if (c != EMPTY) {
                throw new IllegalArgumentException("Wrong field symbol: " + c);
            }
        }
        return board;
    }
}
