package checkers.client;

import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class ServerConnectionTest {

    @Test
    void sendsAndReceivesLines() throws Exception {
        try (ServerSocket server = new ServerSocket(0)) {
            ServerConnection connection = new ServerConnection("localhost", server.getLocalPort());
            BlockingQueue<String> received = new LinkedBlockingQueue<>();
            connection.startListening(new MessageListener() {
                @Override
                public void onMessage(String message) {
                    received.add(message);
                }

                @Override
                public void onDisconnected() {
                    received.add("disconnected");
                }
            });

            try (Socket socket = server.accept()) {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                connection.send("MOVE A3-B4");
                assertEquals("MOVE A3-B4", in.readLine());

                out.println("YOUR_TURN");
                assertEquals("YOUR_TURN", received.poll(2, TimeUnit.SECONDS));
            }
            assertEquals("disconnected", received.poll(2, TimeUnit.SECONDS));
            connection.close();
        }
    }
}
