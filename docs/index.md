# Tic Tac Toe: recorded run

A desktop Tic Tac Toe game against an AI. You start, and the AI looks ahead to the end of the game before each move.

![The game window](https://github.com/ataturhan21/TicTacToe/raw/main/screenshot.png)

This is the real output of 1 command, `./start.sh --check`. It plays every game that a player can play against the AI, with the same rules and AI code as the window.

```text
PASS: rapid clicks, duplicate callbacks, restart, stale callbacks
PASS: all 8 lines win for both players, and a restart clears the board
1 sample game (you are O, the AI is X):
  O X O
  . X .
  . X O
  the AI wins
Every game a player can play against the AI:
  the AI wins: 386
  draws:       183
  you win:     0
OK: the AI lost 0 of 569 games
```

## Play it yourself

```bash
git clone https://github.com/ataturhan21/TicTacToe.git
cd TicTacToe
./start.sh
```

The game opens in its own window. It needs [JDK 17](https://adoptium.net/temurin/releases/?version=17), and an internet connection for the 1st start, which downloads JavaFX. It is a desktop program, so it cannot run in this page.

[What is proven, and what is not](what-is-proven.md) · [Source code](https://github.com/ataturhan21/TicTacToe)
