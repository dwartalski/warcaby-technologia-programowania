package checkers.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/** Reads lines from one client on its own thread and passes them to the game session. */
public class ClientHandler implements Runnable, PlayerConnection {
    private final Socket socket;
    private final CheckersServer server;
    private final PrintWriter out;
    private volatile GameSession session;

    public ClientHandler(Socket socket, CheckersServer server) throws IOException {
        this.socket = socket;
        this.server = server;
        this.out = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
    }

    void setSession(GameSession session) {
        this.session = session;
    }

    @Override
    public void send(String message) {
        synchronized (out) {
            out.println(message);
        }
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                GameSession current = session;
                if (current == null) {
                    send("ERROR Waiting for the second player");
                } else {
                    current.handle(this, line);
                }
            }
        } catch (IOException e) {
            System.err.println("Connection lost: " + e.getMessage());
        } finally {
            disconnected();
        }
    }

    private void disconnected() {
        server.leave(this);
        close();
    }

    GameSession getSession() {
        return session;
    }

    void close() {
        try {
            socket.close();
        } catch (IOException e) {
            System.err.println("Could not close socket: " + e.getMessage());
        }
    }
}
