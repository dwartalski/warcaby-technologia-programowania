package checkers.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void parsesCorrectPosition() {
        Position p = Position.parse("A3");
        assertEquals(0, p.getColumn());
        assertEquals(2, p.getRow());
    }

    @Test
    void parsesLowerCase() {
        assertEquals(new Position(7, 7), Position.parse("h8"));
    }

    @Test
    void toStringGivesSameText() {
        assertEquals("C5", Position.parse("C5").toString());
    }

    @Test
    void wrongPositionThrows() {
        assertThrows(IllegalArgumentException.class, () -> Position.parse("I1"));
        assertThrows(IllegalArgumentException.class, () -> Position.parse("A9"));
        assertThrows(IllegalArgumentException.class, () -> Position.parse("A10"));
        assertThrows(IllegalArgumentException.class, () -> Position.parse(""));
        assertThrows(IllegalArgumentException.class, () -> Position.parse(null));
    }

    @Test
    void darkAndLightFields() {
        assertTrue(Position.parse("A1").isDark());
        assertTrue(Position.parse("B2").isDark());
        assertFalse(Position.parse("B1").isDark());
        assertFalse(Position.parse("A2").isDark());
        assertTrue(Position.parse("H8").isDark());
    }

    @Test
    void stepInAllDirections() {
        Position c3 = Position.parse("C3");
        assertEquals(Position.parse("B4"), c3.step(Direction.UP_LEFT));
        assertEquals(Position.parse("D4"), c3.step(Direction.UP_RIGHT));
        assertEquals(Position.parse("B2"), c3.step(Direction.DOWN_LEFT));
        assertEquals(Position.parse("D2"), c3.step(Direction.DOWN_RIGHT));
    }

    @Test
    void stepOutsideGivesNull() {
        assertNull(Position.parse("A1").step(Direction.DOWN_LEFT));
        assertNull(Position.parse("H8").step(Direction.UP_RIGHT));
        assertNull(Position.parse("A5").step(Direction.UP_LEFT));
    }
}
