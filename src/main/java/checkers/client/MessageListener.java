package checkers.client;

public interface MessageListener {

    void onMessage(String message);

    void onDisconnected();
}
