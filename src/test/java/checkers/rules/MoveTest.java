package checkers.rules;

import checkers.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveTest {

    @Test
    void parsesMove() {
        Move move = Move.parse("A3-B4");
        assertEquals(Position.parse("A3"), move.getFrom());
        assertEquals(Position.parse("B4"), move.getTo());
    }

    @Test
    void parsesLowerCaseAndSpaces() {
        assertEquals(Move.parse("C3-D4"), Move.parse(" c3-d4 "));
    }

    @Test
    void toStringGivesSameText() {
        assertEquals("A3-B4", Move.parse("A3-B4").toString());
    }

    @Test
    void deltas() {
        Move move = Move.parse("C3-E5");
        assertEquals(2, move.columnDelta());
        assertEquals(2, move.rowDelta());
    }

    @Test
    void wrongMoveThrows() {
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3B4"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-B4-C5"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-Z9"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse(null));
    }
}
