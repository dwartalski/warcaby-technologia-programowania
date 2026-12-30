package checkers.protocol;

import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.model.PieceKind;
import checkers.model.Position;

/**
 * Encodes a board as 64 characters: rows 1 to 8, columns A to H in each row.
 * 'w' is a white piece, 'b' a black piece, 'W' and 'B' are kings, '.' an empty field.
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
            if (c != EMPTY) {
                board.setPiece(position, pieceFor(c));
            }
        }
        return board;
    }

    private static Piece pieceFor(char c) {
        switch (c) {
            case 'w':
                return new Piece(Color.WHITE);
            case 'b':
                return new Piece(Color.BLACK);
            case 'W':
                return new Piece(Color.WHITE, PieceKind.KING);
            case 'B':
                return new Piece(Color.BLACK, PieceKind.KING);
            default:
                throw new IllegalArgumentException("Wrong field symbol: " + c);
        }
    }
}
