# What is proven

Each claim this project makes, with its proof. The tests are in [`tests`](https://github.com/ataturhan21/TicTacToe/tree/main/tests), and [GitHub Actions](https://github.com/ataturhan21/TicTacToe/actions/workflows/java-tests.yml) runs them. "Start check" is `./start.sh --check`, whose output is on the [demo page](index.md).

| Claim | Proof | State |
| --- | --- | --- |
| The AI never loses when the player starts | `BoardTest`: all 569 possible games; the AI wins 386, 183 are draws, the player wins 0 | proven |
| The AI is a Minimax search with alpha-beta pruning | [`Board.java`](https://github.com/ataturhan21/TicTacToe/blob/main/tictactoe/src/main/java/com/fx/tictactoejavafx/Board.java): `minimaxWithAlphaBeta`; `BoardTest` runs it in every game | proven |
| 3 marks in any of the 8 lines win, for both players | `BoardTest`: winner rules | proven |
| A restart clears the board and ignores an AI move that was still waiting | `BoardTest`: restart check; `TurnStateTest`: restart and stale callbacks | proven |
| Extra clicks are ignored while the AI is to move | `TurnStateTest`: rapid clicks | proven |
| The JavaFX program compiles and packages | The `game` job in GitHub Actions | proven |

## Not proven yet

| Claim | What is missing | State |
| --- | --- | --- |
| The window opens and looks right on every system | Only 1 screenshot exists; the tests run without a display | not proven |
| The messages for a winner and a draw open | They need a display, so the tests skip them | not proven |
| It starts on Windows with the 2 commands in the README | A recorded run on Windows | not proven |
| It works with other JavaFX versions than `21-ea+5` | A run with each version | not proven |
