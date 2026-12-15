package checkers.model;

public class Board {
    public static final int SIZE = 8;

    private final Field[][] fields = new Field[SIZE][SIZE];

    public Board() {
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                fields[col][row] = new Field(new Position(col, row));
            }
        }
    }

    public Field getField(Position position) {
        return fields[position.getColumn()][position.getRow()];
    }

    public Piece getPiece(Position position) {
        return getField(position).getPiece();
    }

    public void setPiece(Position position, Piece piece) {
        getField(position).setPiece(piece);
    }

    public Piece removePiece(Position position) {
        Piece piece = getPiece(position);
        getField(position).setPiece(null);
        return piece;
    }

    public void movePiece(Position from, Position to) {
        Piece piece = removePiece(from);
        setPiece(to, piece);
    }

    public boolean isEmpty(Position position) {
        return getField(position).isEmpty();
    }

    public int countPieces(Color color) {
        int count = 0;
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                Piece piece = fields[col][row].getPiece();
                if (piece != null && piece.getColor() == color) {
                    count++;
                }
            }
        }
        return count;
    }
}
