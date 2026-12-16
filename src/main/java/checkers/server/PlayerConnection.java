package checkers.server;

/** Where the session sends messages for one player. Lets tests replace the socket. */
public interface PlayerConnection {

    void send(String message);
}
