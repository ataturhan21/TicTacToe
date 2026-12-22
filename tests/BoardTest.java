package com.fx.tictactoejavafx;

/** Plays every possible game against the AI. Needs no display and no JavaFX. */
public class BoardTest {
    private static int aiWins;
    private static int draws;
    private static int userWins;

    public static void main(String[] args) {
        checkWinnerRules();
        showGame(new int[] {0, 8, 2, 3, 7, 5, 6, 1, 4});
        playAll(new int[0]);
        System.out.println("Every game a player can play against the AI:");
        System.out.println("  the AI wins: " + aiWins);
        System.out.println("  draws:       " + draws);
        System.out.println("  you win:     " + userWins);
        check(userWins == 0, "the AI must never lose");
        check(aiWins > 0 && draws > 0, "the games must include wins and draws");
        System.out.println("OK: the AI lost 0 of " + (aiWins + draws) + " games");
    }

    private static void checkWinnerRules() {
        int[][] lines = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}};
        for (int player : new int[] {Board.USER, Board.AI}) {
            for (int[] line : lines) {
                Board board = new Board();
                board.play(line[0], player);
                board.play(line[1], player);
                check(!board.isWinner(player), "2 marks must not win");
                board.play(line[2], player);
                check(board.isWinner(player) && !board.isWinner(-player), "3 marks in a line must win");
                board.reset();
                check(!board.isWinner(player) && board.isFree(line[0]), "a restart must clear the board");
            }
        }
        System.out.println("PASS: all 8 lines win for both players, and a restart clears the board");
    }

    /** Prints 1 game: the player takes the first free cell of the given order. */
    private static void showGame(int[] order) {
        Board board = new Board();
        char[] cells = ".........".toCharArray();
        while (!over(board)) {
            for (int position : order) {
                if (board.isFree(position)) {
                    board.play(position, Board.USER);
                    cells[position] = 'O';
                    break;
                }
            }
            if (!over(board)) {
                int move = board.bestAiMove();
                board.play(move, Board.AI);
                cells[move] = 'X';
            }
        }
        System.out.println("1 sample game (you are O, the AI is X):");
        for (int row = 0; row < 3; row++) {
            System.out.println("  " + cells[row * 3] + " " + cells[row * 3 + 1] + " " + cells[row * 3 + 2]);
        }
        System.out.println(board.isWinner(Board.AI) ? "  the AI wins" : board.isWinner(Board.USER) ? "  you win" : "  a draw");
    }

    private static void playAll(int[] moves) {
        for (int position = 0; position < 9; position++) {
            Board next = replay(moves);
            if (!next.isFree(position)) continue;
            next.play(position, Board.USER);
            if (next.isWinner(Board.USER)) { userWins++; continue; }
            if (next.isBoardFull()) { draws++; continue; }
            int answer = next.bestAiMove();
            check(answer >= 0 && next.isFree(answer), "the AI must choose a free cell");
            next.play(answer, Board.AI);
            if (next.isWinner(Board.AI)) { aiWins++; continue; }
            int[] longer = java.util.Arrays.copyOf(moves, moves.length + 2);
            longer[moves.length] = position;
            longer[moves.length + 1] = answer;
            playAll(longer);
        }
    }

    private static Board replay(int[] moves) {
        Board board = new Board();
        for (int i = 0; i < moves.length; i++) board.play(moves[i], i % 2 == 0 ? Board.USER : Board.AI);
        return board;
    }

    private static boolean over(Board board) {
        return board.isWinner(Board.USER) || board.isWinner(Board.AI) || board.isBoardFull();
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
