package checkers.game;

import checkers.model.Board;
import checkers.model.BoardFactory;
import checkers.model.Color;
import checkers.model.Piece;
import checkers.rules.LegalMoveGenerator;
import checkers.rules.Move;
import checkers.rules.MoveExecutor;
import checkers.rules.MoveGenerator;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final Board board;
    private final MoveGenerator moveGenerator = new LegalMoveGenerator();
    private final MoveExecutor moveExecutor = new MoveExecutor();
    private final List<GameListener> listeners = new ArrayList<>();
    private GameState state = new WaitingForPlayers();
    private Color winner;

    public Game() {
        this(new BoardFactory().createStartBoard());
    }

    public Game(Board board) {
        this.board = board;
    }

    public void addListener(GameListener listener) {
        listeners.add(listener);
    }

    public void removeListener(GameListener listener) {
        listeners.remove(listener);
    }

    public void start() {
        state.start(this);
    }

    public void makeMove(Color player, Move move) {
        state.makeMove(this, player, move);
    }

    public void finish(Color winner) {
        this.winner = winner;
        setState(new Finished(winner));
        for (GameListener listener : listeners) {
            listener.onGameOver(winner);
        }
    }

    void doMove(Color player, Move move) {
        Piece piece = board.getPiece(move.getFrom());
        if (piece == null) {
            throw new GameException("There is no piece on " + move.getFrom());
        }
        if (piece.getColor() != player) {
            throw new GameException("This is not your piece");
        }
        if (!moveGenerator.legalMoves(board, player).contains(move)) {
            throw new GameException("Move " + move + " is not allowed");
        }
        moveExecutor.execute(board, move);
        for (GameListener listener : listeners) {
            listener.onBoardChanged(board);
        }
    }

    void setState(GameState state) {
        this.state = state;
        if (state.getTurn() != null) {
            for (GameListener listener : listeners) {
                listener.onTurnChanged(state.getTurn());
            }
        }
    }

    public Board getBoard() {
        return board;
    }

    public Color getTurn() {
        return state.getTurn();
    }

    public boolean isStarted() {
        return !(state instanceof WaitingForPlayers);
    }

    public boolean isFinished() {
        return state.isFinished();
    }

    public Color getWinner() {
        return winner;
    }
}
