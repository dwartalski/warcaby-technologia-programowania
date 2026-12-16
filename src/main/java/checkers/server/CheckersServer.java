package checkers.server;

import checkers.protocol.Protocol;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/** Accepts clients and pairs every two of them into a new {@link GameSession}. */
public class CheckersServer {
    private final ServerSocket serverSocket;
    private ClientHandler waiting;

    public CheckersServer(int port) throws IOException {
        this.serverSocket = new ServerSocket(port);
    }

    public int getPort() {
        return serverSocket.getLocalPort();
    }

    /** Blocks and accepts clients until the server socket is closed. */
    public void start() throws IOException {
        System.out.println("Server listening on port " + getPort());
        while (!serverSocket.isClosed()) {
            Socket socket = serverSocket.accept();
            ClientHandler handler = new ClientHandler(socket, this);
            join(handler);
            new Thread(handler, "client-" + socket.getPort()).start();
        }
    }

    private synchronized void join(ClientHandler handler) {
        if (waiting == null) {
            waiting = handler;
            System.out.println("First player connected, waiting for the second one");
            return;
        }
        GameSession session = new GameSession(waiting, handler);
        waiting.setSession(session);
        handler.setSession(session);
        waiting = null;
        System.out.println("Second player connected, game starts");
        session.start();
    }

    /** Same lock as join(), so a player cannot leave while being paired. */
    synchronized void leave(ClientHandler handler) {
        if (waiting == handler) {
            waiting = null;
        } else if (handler.getSession() != null) {
            handler.getSession().playerLeft(handler);
        }
    }

    public void stop() throws IOException {
        serverSocket.close();
    }

    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : Protocol.DEFAULT_PORT;
        new CheckersServer(port).start();
    }
}
