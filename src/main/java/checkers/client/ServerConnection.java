package checkers.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ServerConnection implements Connection {
    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;

    public ServerConnection(String host, int port) throws IOException {
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        out = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
    }

    public void startListening(MessageListener listener) {
        Thread thread = new Thread(() -> {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    listener.onMessage(line);
                }
            } catch (IOException e) {
                // the socket was closed, by us or by the server: reported below as a disconnect
            }
            listener.onDisconnected();
        }, "server-reader");
        thread.setDaemon(true);
        thread.start();
    }

    @Override
    public void send(String message) {
        out.println(message);
    }

    @Override
    public void close() {
        try {
            socket.close();
        } catch (IOException e) {
            System.out.println("Could not close connection");
        }
    }
}
