package checkers.client;

import checkers.protocol.Protocol;

import java.io.IOException;
import java.util.Scanner;

public class ClientApp {

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : Protocol.DEFAULT_PORT;

        ServerConnection connection;
        try {
            connection = new ServerConnection(host, port);
        } catch (IOException e) {
            System.out.println("Cannot connect to " + host + ":" + port);
            return;
        }
        System.out.println("Connected to " + host + ":" + port + ", waiting for the second player...");

        ClientController controller = new ClientController(new ClientModel(), new ConsoleView(), connection);
        connection.startListening(controller);

        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            if (!controller.handleInput(scanner.nextLine())) {
                break;
            }
        }
        connection.close();
    }
}
