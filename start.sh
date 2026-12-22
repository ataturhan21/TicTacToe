#!/usr/bin/env bash
# 1-command start: fetches JavaFX, compiles the game and opens its window.
#   ./start.sh           play the game (needs a display)
#   ./start.sh --check   play every possible game against the AI, without a display
# Needs JDK 17. The Maven wrapper fetches Maven and JavaFX itself.
set -euo pipefail
cd "$(dirname "$0")"
bin="${JAVA_HOME:+$JAVA_HOME/bin/}"
"${bin}javac" -version >/dev/null 2>&1 || { echo "Install JDK 17 first: https://adoptium.net/temurin/releases/?version=17" >&2; exit 1; }
if [ "${1:-}" = --check ]; then
  src=tictactoe/src/main/java/com/fx/tictactoejavafx
  "${bin}javac" -d out "$src/Board.java" "$src/TurnState.java" tests/*.java
  "${bin}java" -cp out com.fx.tictactoejavafx.TurnStateTest
  exec "${bin}java" -cp out com.fx.tictactoejavafx.BoardTest
fi
cd tictactoe
exec sh ./mvnw --quiet clean javafx:run
