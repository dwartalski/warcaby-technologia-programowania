package checkers.rules;

import checkers.model.Color;
import checkers.model.Direction;

import java.util.ArrayList;
import java.util.List;

/**
 * Rules 3-5 for a man: it moves one field forward and captures an adjacent
 * piece forward or backward.
 */
public class ManMoves extends AbstractPieceMoves {

    @Override
    protected int reach() {
        return 1;
    }

    /** White starts on rows 1-3 and moves up, black moves down. */
    @Override
    protected List<Direction> moveDirections(Color color) {
        int forward = color == Color.WHITE ? 1 : -1;
        List<Direction> directions = new ArrayList<>();
        for (Direction direction : Direction.values()) {
            if (direction.getRowStep() == forward) {
                directions.add(direction);
            }
        }
        return directions;
    }
}
