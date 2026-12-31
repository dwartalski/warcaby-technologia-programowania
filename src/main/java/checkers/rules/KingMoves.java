package checkers.rules;

import checkers.model.Board;
import checkers.model.Color;
import checkers.model.Direction;

import java.util.List;

/**
 * Rule 8 for a king: it moves any number of free fields along a diagonal,
 * forward and backward, and captures a piece from any distance.
 */
public class KingMoves extends AbstractPieceMoves {

    @Override
    protected int reach() {
        return Board.SIZE - 1;
    }

    @Override
    protected List<Direction> moveDirections(Color color) {
        return List.of(Direction.values());
    }
}
