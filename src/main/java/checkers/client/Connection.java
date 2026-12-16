package checkers.client;

public interface Connection {

    void send(String message);

    void close();
}
