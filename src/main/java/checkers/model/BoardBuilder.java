package checkers.model;

public class BoardBuilder {
    private final Board board = new Board();

    public BoardBuilder white(String position) {
        return put(position, new Piece(Color.WHITE));
    }

    public BoardBuilder black(String position) {
        return put(position, new Piece(Color.BLACK));
    }

    public BoardBuilder whiteKing(String position) {
        return put(position, new Piece(Color.WHITE, PieceKind.KING));
    }

    public BoardBuilder blackKing(String position) {
        return put(position, new Piece(Color.BLACK, PieceKind.KING));
    }

    private BoardBuilder put(String position, Piece piece) {
        board.setPiece(Position.parse(position), piece);
        return this;
    }

    public Board build() {
        return board;
    }
}
