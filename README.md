# Checkers

Client-server checkers game (8x8) written in Java.

## Requirements

- Java 17+
- Maven

## Build

```
mvn package
```

This compiles the code into `target/classes` and runs all tests.

## Run

Start the server (default port 5000):

```
java -cp target/classes checkers.server.CheckersServer [port]
```

Start two clients, each in its own terminal (defaults: `localhost`, port 5000):

```
java -cp target/classes checkers.client.ClientApp [host] [port]
```

The first client plays white (`w`) and moves first, the second plays black (`b`).
The server pairs every two connected clients into a separate game.

## How to play

- Type a move as `FROM-TO`, for example `A3-B4`. Columns are A-H, rows are 1-8.
- Pieces move one field diagonally forward. A capture jumps over an opponent piece
  to the empty field right behind it, for example `B4-D6`.
- A player wins by capturing all opponent pieces, or when the opponent disconnects.
- Type `exit` to quit.

Not supported in this iteration: forced captures, multiple captures, kings, draws.

## Protocol

Text lines over TCP.

| Direction | Message | Meaning |
|---|---|---|
| client → server | `MOVE A3-B4` | make a move |
| server → client | `WELCOME WHITE` / `WELCOME BLACK` | your color |
| server → client | `BOARD <64 chars>` | board state, rows 1→8, columns A→H; `w`, `b`, `.` |
| server → client | `YOUR_TURN` | you can move now |
| server → client | `OK` | your move was accepted |
| server → client | `ERROR <reason>` | your move or command was rejected |
| server → client | `GAME_OVER WHITE` / `GAME_OVER BLACK` | the game ended, the winner |

## Diagrams

PlantUML sources are in `docs/uml`:

- `class-diagram.puml` – all classes
- `model.puml` – board model
- `game-states.puml` – game states
- `send-move-sequence.puml` – sending a move
