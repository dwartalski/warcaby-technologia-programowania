package checkers.game;

import checkers.model.Color;

public class GameResult {
    private final Color winner;
    private final String reason;

    private GameResult(Color winner, String reason) {
        this.winner = winner;
        this.reason = reason;
    }

    public static GameResult win(Color winner, String reason) {
        return new GameResult(winner, reason);
    }

    public static GameResult draw(String reason) {
        return new GameResult(null, reason);
    }

    public Color getWinner() {
        return winner;
    }

    public String getReason() {
        return reason;
    }

    public boolean isDraw() {
        return winner == null;
    }
}
