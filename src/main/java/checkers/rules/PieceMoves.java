package checkers.rules;

import checkers.model.Board;
import checkers.model.Position;

import java.util.List;

/**
 * Strategy for one kind of piece (man or king). It finds all moves and
 * captures that a single piece can make from its field.
 */
public interface PieceMoves {

    /** Moves without capture of the piece standing on {@code from}. */
    List<Move> moves(Board board, Position from);

    /**
     * Capture sequences of the piece standing on {@code from}. Each move is
     * a whole sequence: it ends only when no further capture is possible.
     */
    List<Move> captures(Board board, Position from);
}
