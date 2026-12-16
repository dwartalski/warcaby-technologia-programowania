package checkers.server;

import checkers.rules.Move;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandParserTest {
    private final CommandParser parser = new CommandParser();

    @Test
    void parsesMove() {
        Command command = parser.parse("MOVE A3-B4");
        MoveCommand move = assertInstanceOf(MoveCommand.class, command);
        assertEquals(Move.parse("A3-B4"), move.getMove());
    }

    @Test
    void parsesLowerCaseAndExtraSpaces() {
        MoveCommand move = assertInstanceOf(MoveCommand.class, parser.parse("  move   c3-d4 "));
        assertEquals(Move.parse("C3-D4"), move.getMove());
    }

    @Test
    void unknownCommandThrows() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse("JUMP A3-B4"));
    }

    @Test
    void wrongArgumentsThrow() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse("MOVE"));
        assertThrows(IllegalArgumentException.class, () -> parser.parse("MOVE A3-B4 C5"));
        assertThrows(IllegalArgumentException.class, () -> parser.parse("MOVE A3B4"));
    }

    @Test
    void emptyLineThrows() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse(""));
        assertThrows(IllegalArgumentException.class, () -> parser.parse(null));
    }
}
