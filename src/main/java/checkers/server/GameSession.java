package checkers.server;

import checkers.game.Game;
import checkers.game.GameException;
import checkers.game.GameListener;
import checkers.model.Board;
import checkers.model.Color;
import checkers.protocol.Protocol;
import checkers.rules.Move;

/**
 * One game between two connected players. Runs client commands on the game
 * and, as a {@link GameListener}, sends every state change to both players.
 * Methods are synchronized because each client has its own thread.
 */
public class GameSession implements GameListener {
    private final Game game;
    private final PlayerConnection white;
    private final PlayerConnection black;
    private final CommandParser parser = new CommandParser();

    public GameSession(PlayerConnection white, PlayerConnection black) {
        this(new Game(), white, black);
    }

    public GameSession(Game game, PlayerConnection white, PlayerConnection black) {
        this.game = game;
        this.white = white;
        this.black = black;
    }

    public synchronized void start() {
        white.send(Protocol.welcome(Color.WHITE));
        black.send(Protocol.welcome(Color.BLACK));
        game.addListener(this);
        onBoardChanged(game.getBoard());
        game.start();
    }

    /** Handles one line sent by a player; wrong commands and moves are answered with ERROR. */
    public synchronized void handle(PlayerConnection from, String line) {
        try {
            parser.parse(line).execute(this, colorOf(from));
        } catch (IllegalArgumentException | GameException e) {
            from.send(Protocol.error(e.getMessage()));
        }
    }

    void move(Color player, Move move) {
        game.makeMove(player, move);
        connectionOf(player).send(Protocol.OK);
    }

    /** The other player wins when someone disconnects during the game. */
    public synchronized void playerLeft(PlayerConnection connection) {
        if (game.isStarted() && !game.isFinished()) {
            game.finish(colorOf(connection).opposite());
        }
    }

    public synchronized boolean isFinished() {
        return game.isFinished();
    }

    @Override
    public void onBoardChanged(Board board) {
        broadcast(Protocol.board(board));
    }

    @Override
    public void onTurnChanged(Color turn) {
        connectionOf(turn).send(Protocol.YOUR_TURN);
    }

    @Override
    public void onGameOver(Color winner) {
        broadcast(Protocol.gameOver(winner));
    }

    private void broadcast(String message) {
        white.send(message);
        black.send(message);
    }

    private Color colorOf(PlayerConnection connection) {
        if (connection == white) {
            return Color.WHITE;
        }
        if (connection == black) {
            return Color.BLACK;
        }
        throw new IllegalArgumentException("Connection is not part of this session");
    }

    private PlayerConnection connectionOf(Color color) {
        return color == Color.WHITE ? white : black;
    }
}
