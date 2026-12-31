package checkers.rules;

import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Direction;
import checkers.model.Piece;
import checkers.model.Position;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Search of moves shared by men and kings (Template Method). Subclasses only
 * say how far the piece reaches along a diagonal and in which directions it
 * may move without capturing. Captures are possible in all four directions.
 */
public abstract class AbstractPieceMoves implements PieceMoves {

    /** How many fields the piece can pass along one diagonal. */
    protected abstract int reach();

    /** Directions of moves without capture. */
    protected abstract List<Direction> moveDirections(Color color);

    @Override
    public List<Move> moves(Board board, Position from) {
        Color color = board.getPiece(from).getColor();
        List<Move> moves = new ArrayList<>();
        for (Direction direction : moveDirections(color)) {
            Position to = from.step(direction);
            for (int i = 0; i < reach() && to != null && board.isEmpty(to); i++) {
                moves.add(new Move(from, to));
                to = to.step(direction);
            }
        }
        return moves;
    }

    @Override
    public List<Move> captures(Board board, Position from) {
        Color color = board.getPiece(from).getColor();
        List<Position> path = new ArrayList<>();
        path.add(from);
        List<Move> result = new ArrayList<>();
        searchCaptures(board, color, path, new HashSet<>(), result);
        return result;
    }

    /**
     * Depth-first search of capture sequences. Captured pieces stay on the
     * board until the move ends, so they block the way and cannot be jumped
     * a second time.
     */
    private void searchCaptures(Board board, Color color, List<Position> path,
                                Set<Position> captured, List<Move> result) {
        Position current = path.get(path.size() - 1);
        boolean continued = false;
        for (Direction direction : Direction.values()) {
            Position enemy = findEnemy(board, color, path.get(0), current, direction, captured);
            if (enemy == null) {
                continue;
            }
            captured.add(enemy);
            for (Position landing : landings(board, path.get(0), enemy, direction)) {
                path.add(landing);
                searchCaptures(board, color, path, captured, result);
                path.remove(path.size() - 1);
                continued = true;
            }
            captured.remove(enemy);
        }
        if (!continued && path.size() > 1) {
            result.add(new Move(path));
        }
    }

    /** First piece within reach in the given direction, if it can be captured. */
    private Position findEnemy(Board board, Color color, Position start, Position current,
                               Direction direction, Set<Position> captured) {
        Position field = current.step(direction);
        int distance = 1;
        while (field != null && isFree(board, start, field)) {
            if (distance == reach()) {
                return null;
            }
            field = field.step(direction);
            distance++;
        }
        if (field == null || captured.contains(field)) {
            return null;
        }
        Piece piece = board.getPiece(field);
        return piece.getColor() != color ? field : null;
    }

    /** Free fields right behind the captured piece where the piece can land. */
    private List<Position> landings(Board board, Position start, Position enemy, Direction direction) {
        List<Position> landings = new ArrayList<>();
        Position field = enemy.step(direction);
        while (field != null && isFree(board, start, field) && landings.size() < reach()) {
            landings.add(field);
            field = field.step(direction);
        }
        return landings;
    }

    /** The field the moving piece started from counts as free during its move. */
    private static boolean isFree(Board board, Position start, Position field) {
        return field.equals(start) || board.isEmpty(field);
    }
}
