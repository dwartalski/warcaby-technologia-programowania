package checkers.server;

import checkers.model.Color;
import checkers.rules.Move;

public class MoveCommand implements Command {
    private final Move move;

    public MoveCommand(Move move) {
        this.move = move;
    }

    public Move getMove() {
        return move;
    }

    @Override
    public void execute(GameSession session, Color player) {
        session.move(player, move);
    }
}
