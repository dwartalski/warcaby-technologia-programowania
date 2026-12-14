package checkers.model;

public class BoardFactory {
    public static final int START_ROWS = 3;

    public Board createEmptyBoard() {
        return new Board();
    }

    public Board createStartBoard() {
        Board board = new Board();
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                Position position = new Position(col, row);
                if (!position.isDark()) {
                    continue;
                }
                if (row < START_ROWS) {
                    board.setPiece(position, new Piece(Color.WHITE));
                } else if (row >= Board.SIZE - START_ROWS) {
                    board.setPiece(position, new Piece(Color.BLACK));
                }
            }
        }
        return board;
    }
}
