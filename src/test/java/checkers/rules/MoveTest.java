package checkers.rules;

import checkers.model.Position;

import java.util.List;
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
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-Z9"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse(null));
    }

    @Test
    void parsesPathOfJumps() {
        Move move = Move.parse("A3-C5-E7");
        assertEquals(List.of(Position.parse("A3"), Position.parse("C5"), Position.parse("E7")), move.getPath());
        assertEquals(Position.parse("A3"), move.getFrom());
        assertEquals(Position.parse("E7"), move.getTo());
        assertEquals("A3-C5-E7", move.toString());
    }

    @Test
    void equalityUsesWholePath() {
        assertEquals(Move.parse("A3-C5-E7"), Move.parse("a3-c5-e7"));
        assertNotEquals(Move.parse("A3-C5-E7"), Move.parse("A3-E7"));
        assertEquals(new Move(Position.parse("A3"), Position.parse("B4")), Move.parse("A3-B4"));
    }

    @Test
    void wrongPathThrows() {
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3-C5-"));
        assertThrows(IllegalArgumentException.class, () -> Move.parse("A3--C5"));
        assertThrows(IllegalArgumentException.class, () -> new Move(List.of(Position.parse("A3"))));
    }
}
