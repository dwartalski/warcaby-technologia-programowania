package checkers.server;

import checkers.model.Color;

/** A message from a client turned into an object that knows how to run itself. */
public interface Command {

    void execute(GameSession session, Color player);
}
