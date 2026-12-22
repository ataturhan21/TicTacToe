# Tic Tac Toe with JavaFX

**Live demo:** https://ataturhan21.github.io/TicTacToe/ (a recorded run; the game itself is a desktop program)

Each claim and its proof: [What is proven](docs/what-is-proven.md).

[![Tic Tac Toe checks](https://github.com/ataturhan21/TicTacToe/actions/workflows/java-tests.yml/badge.svg)](https://github.com/ataturhan21/TicTacToe/actions/workflows/java-tests.yml)

A desktop Tic Tac Toe game with a JavaFX interface and an AI opponent.

![Tic Tac Toe Screenshot](screenshot.png)

## Requirements

- JDK 17, matching the compiler target in [pom.xml](tictactoe/pom.xml).
- Maven is not needed for `start.sh`: the Maven wrapper in this repository fetches it. The other commands below use `mvn` on your PATH.
- A graphical desktop session and internet access for the first Maven dependency download.

The project currently pins JavaFX `21-ea+5`. The existing dependency versions are preserved; compatibility with other JavaFX versions is not established here.

## Run locally

```bash
git clone https://github.com/ataturhan21/TicTacToe.git
cd TicTacToe
./start.sh
```

To play every possible game against the AI without a display, run `./start.sh --check`. `start.sh` finds the nested Maven project relative to its own location and preserves the current display configuration.

On Windows, or to run Maven directly:

```text
cd tictactoe
mvn clean javafx:run
```

To compile and package without opening a game window, run from the repository root:

```bash
mvn -f tictactoe/pom.xml clean package
```

## Run the tests

The checks need only a JDK, no display or Maven. From the repository root:

```bash
./start.sh --check
```

A successful run ends with a line starting with `OK:`. GitHub Actions runs the same checks and a Maven package build on every push and pull request.

## Play

Click an empty cell to make your move (you play O), then wait for the AI (X). The game announces a winner or a draw. When the game ends, **Restart** becomes available and clears the board.

## Project guide

| Path | Contents |
| --- | --- |
| [TicTacToe.java](tictactoe/src/main/java/com/fx/tictactoejavafx/TicTacToe.java) | Board window, clicks and messages |
| [Board.java](tictactoe/src/main/java/com/fx/tictactoejavafx/Board.java) | Board state, winner rules and AI moves |
| [TurnState.java](tictactoe/src/main/java/com/fx/tictactoejavafx/TurnState.java) | Blocks extra clicks while the AI move is pending and ignores stale AI callbacks |
| [tests/TurnStateTest.java](tests/TurnStateTest.java) | Headless checks for turn sequencing |
| [tests/BoardTest.java](tests/BoardTest.java) | Headless check of the winner rules and of every game against the AI |
| [start.sh](start.sh) | 1-command start |
| [Resources](tictactoe/src/main/resources/) | O and X mark images |
| [pom.xml](tictactoe/pom.xml) | Java, JavaFX, and Maven configuration |
| [script.sh](script.sh) | Launcher that uses `mvn` from your PATH |

If Maven reports a Java version error, compare `java -version` with `mvn -version`; Maven may be using a different JDK. If no window opens in a remote session, configure your desktop display before launching.

## Copyright

© Ata Turhan. All rights reserved. This repository has no open-source license: its code may not be copied, modified or redistributed.
