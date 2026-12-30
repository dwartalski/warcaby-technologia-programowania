package checkers.protocol;

import checkers.model.Board;
import checkers.model.Color;

/**
 * Text protocol shared by the server and the client. Every message is one line.
 *
 * <pre>
 * client -> server:  MOVE A3-B4
 * server -> client:  WELCOME WHITE|BLACK, BOARD &lt;64 chars&gt;, YOUR_TURN,
 *                    OK, ERROR &lt;reason&gt;, GAME_OVER WHITE|BLACK
 * </pre>
 */
public final class Protocol {
    public static final int DEFAULT_PORT = 5000;

    public static final String MOVE = "MOVE";
    public static final String WELCOME = "WELCOME";
    public static final String BOARD = "BOARD";
    public static final String YOUR_TURN = "YOUR_TURN";
    public static final String OK = "OK";
    public static final String ERROR = "ERROR";
    public static final String GAME_OVER = "GAME_OVER";
    public static final String JOIN = "JOIN";
    public static final String RESIGN = "RESIGN";
    public static final String DRAW = "DRAW";

    public static final String MODE_PVP = "PVP";
    public static final String MODE_BOT = "BOT";

    public static final String NO_PIECES = "NO_PIECES";
    public static final String NO_MOVES = "NO_MOVES";
    public static final String RESIGNED = "RESIGNED";
    public static final String DISCONNECTED = "DISCONNECTED";
    public static final String KING_MOVES = "KING_MOVES";
    public static final String REPETITION = "REPETITION";

    private Protocol() {
    }

    public static String welcome(Color color) {
        return WELCOME + " " + color;
    }

    public static String board(Board board) {
        return BOARD + " " + BoardCodec.encode(board);
    }

    public static String error(String reason) {
        return ERROR + " " + reason;
    }

    public static String gameOver(Color winner) {
        return GAME_OVER + " " + winner;
    }
}
