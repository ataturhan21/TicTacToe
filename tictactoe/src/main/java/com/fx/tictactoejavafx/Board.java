package com.fx.tictactoejavafx;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** The board, the winner rules and the AI, without any window code. */
final class Board {
    static final int AI = -1;
    static final int USER = 1;

    private final int[] gameStates = new int[9];
    private List<Integer> rows = new ArrayList<Integer>(Arrays.asList(0, 0, 0));
    private List<Integer> cols = new ArrayList<Integer>(Arrays.asList(0, 0, 0));
    private int diagonal = 0;
    private int antidiagonal = 0;
    private int total_moves = 0;

    boolean isFree(int position) {
        return gameStates[position] == 0;
    }

    void play(int position, int player) {
        gameStates[position] = player;
        storeMove(position, player);
    }

    void reset() {
        rows = new ArrayList<Integer>(Arrays.asList(0, 0, 0));
        cols = new ArrayList<Integer>(Arrays.asList(0, 0, 0));
        diagonal = 0;
        antidiagonal = 0;
        total_moves = 0;
        Arrays.fill(gameStates, 0);
    }

    // Records the move made by a player on the game board.
    void storeMove(int position, int activePlayer) {
        // Calculate the row and column indices based on the position.
        int row = position / 3, col = position % 3;

        // Update the sums of the corresponding row and column with the value of the active player.
        rows.set(row, rows.get(row) + activePlayer);
        cols.set(col, cols.get(col) + activePlayer);

        // Update the sum of the main diagonal if the move is on it.
        if (row == col)
            diagonal += activePlayer;

        // Update the sum of the antidiagonal if the move is on it.
        if (row + col == 2)
            antidiagonal += activePlayer;

        // Increment the total moves count.
        total_moves += 1;
    }

    void removeMove(int position, int activePlayer) {
        storeMove(position, -1 * activePlayer);
        total_moves -= 2;
    }

    boolean isWinner(int player) {
        for (int row : rows)
            if (row * player == rows.size())
                return true;
        for (int col : cols)
            if (col * player == cols.size())
                return true;
        if (diagonal * player == rows.size() ||
        antidiagonal * player == rows.size())
            return true;
        else
            return false;
    }

    boolean isBoardFull() {
            return total_moves == rows.size() * cols.size();
    }

    // Finds the move for the AI player, or -1 when the board is full.
    int bestAiMove() {
        int bestMove = -1; // Initialize the best move index
        int bestScore = Integer.MAX_VALUE; // Initialize the best score to the highest possible value
        int alpha = Integer.MIN_VALUE; // Initialize alpha to the lowest possible value
        int beta = Integer.MAX_VALUE; // Initialize beta to the highest possible value

        // Loop through all possible moves
        for (int i = 0; i < 9; i++) {
            if (gameStates[i] == 0) { // If the current move is valid
                gameStates[i] = AI; // Set the current move for the AI player
                storeMove(i, AI); // Store the current move
                int score = minimaxWithAlphaBeta(0, USER, alpha, beta); // Calculate the score using minimax with alpha-beta pruning
                removeMove(i, AI); // Remove the current move
                gameStates[i] = 0; // Reset the current move

                // Update the best move if the current move has a better score
                if (score < bestScore) {
                    bestScore = score; // Update the best score
                    bestMove = i; // Update the best move index
                }
            }
        }
        return bestMove;
    }

    // Method to perform the minimax algorithm with alpha-beta pruning
    int minimaxWithAlphaBeta(int depth, int player, int alpha, int beta) {
        // Check if the user has won
        if (isWinner(USER)) return 10 - depth;
        // Check if the AI has won
        if (isWinner(AI)) return depth - 10;
        // Check if the board is full (draw)
        if (isBoardFull()) return 0;

        if (player == USER) { // If it's the user's turn
            int bestScore = Integer.MIN_VALUE; // Initialize the best score to the lowest possible value
            // Loop through all possible moves
            for (int i = 0; i < 9; i++) {
                if (gameStates[i] == 0) { // If the current move is valid
                    gameStates[i] = USER; // Set the current move for the user
                    storeMove(i, USER); // Store the current move
                    int score = minimaxWithAlphaBeta(depth + 1, AI, alpha, beta); // Recursively calculate the score for the next move by the AI
                    removeMove(i, USER); // Remove the current move
                    gameStates[i] = 0; // Reset the current move
                    bestScore = Math.max(score, bestScore); // Update the best score
                    alpha = Math.max(alpha, bestScore); // Update alpha with the maximum of itself and the best score
                    if (alpha >= beta) // Check if pruning is possible
                        break; // Exit the loop if pruning condition is met
                }
            }
            return bestScore; // Return the best score
        } else { // If it's the AI's turn
            int bestScore = Integer.MAX_VALUE; // Initialize the best score to the highest possible value
            // Loop through all possible moves
            for (int i = 0; i < 9; i++) {
                if (gameStates[i] == 0) { // If the current move is valid
                    gameStates[i] = AI; // Set the current move for the AI
                    storeMove(i, AI); // Store the current move
                    int score = minimaxWithAlphaBeta(depth + 1, USER, alpha, beta); // Recursively calculate the score for the next move by the user
                    removeMove(i, AI); // Remove the current move
                    gameStates[i] = 0; // Reset the current move
                    bestScore = Math.min(score, bestScore); // Update the best score
                    beta = Math.min(beta, bestScore); // Update beta with the minimum of itself and the best score
                    if (beta <= alpha) // Check if pruning is possible
                        break; // Exit the loop if pruning condition is met
                }
            }
            return bestScore; // Return the best score
        }
    }
}
