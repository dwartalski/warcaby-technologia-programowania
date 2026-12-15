package checkers.model;

public class BoardPrinter {

    public String print(Board board) {
        StringBuilder sb = new StringBuilder();
        sb.append("  A B C D E F G H\n");
        for (int row = Board.SIZE - 1; row >= 0; row--) {
            sb.append(row + 1).append(' ');
            for (int col = 0; col < Board.SIZE; col++) {
                Field field = board.getField(new Position(col, row));
                if (!field.isEmpty()) {
                    sb.append(field.getPiece().getSymbol());
                } else if (field.isDark()) {
                    sb.append('.');
                } else {
                    sb.append(' ');
                }
                sb.append(' ');
            }
            sb.append(row + 1).append('\n');
        }
        sb.append("  A B C D E F G H\n");
        return sb.toString();
    }
}
