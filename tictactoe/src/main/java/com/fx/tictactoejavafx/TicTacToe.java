package com.fx.tictactoejavafx;

import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Map;

public class TicTacToe extends Application {
    // UI components
    private final GridPane gridPane = new GridPane();
    private final BorderPane borderPane = new BorderPane();
    private final Label title = new Label("Tic Tac Toe");
    private final Button[] btns = new Button[9];
    private final Button restartButton = new Button("Restart");
    
    // Game state variables
    private boolean gameOver = false;
    private final TurnState turnState = new TurnState();
    private PauseTransition pendingAiMove;
    private static final int AI = Board.AI;
    private static final int USER = Board.USER;
    private final Map<Integer, String> players = Map.of(USER, "O", AI, "X");
    private final Board board = new Board();
    private final Font font = Font.font("Arial", FontWeight.BOLD, 40);
    // Each mark image is decoded once and shared by every ImageView on the board.
    private final Image userMark = loadMark("/assets/circle.png");
    private final Image aiMark = loadMark("/assets/cross.png");
    public static void main(String[] args) {
        launch(args);
    }

    // Method to initialize the UI
    @Override
    public void start(Stage stage) {
        this.createGUI();
        this.handleEvent();
        Scene scene = new Scene(borderPane, 600, 600);
        stage.setTitle("Tic Tac Toe");
        stage.setScene(scene);
        stage.show();
    }

    public void createGUI() {
        title.setFont(font);
        restartButton.setFont(font);
        restartButton.setDisable(!gameOver);

        borderPane.setTop(title);
        borderPane.setBottom(restartButton);
        BorderPane.setAlignment(title, Pos.CENTER);
        BorderPane.setAlignment(restartButton, Pos.CENTER);
        borderPane.setPadding(new Insets(15, 15, 15, 15));

        int label = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Button button = new Button();
                button.setId(String.valueOf(label));
                button.setFont(font);
                button.setPrefHeight(150);
                button.setPrefWidth(150);
                gridPane.add(button, j, i); 
                gridPane.setAlignment(Pos.CENTER);
                btns[label++] = button;
            }
        }
        borderPane.setCenter(gridPane);
    }

    public void handleEvent() {
        restartButton.setOnAction(actionEvent -> {
            if (pendingAiMove != null) pendingAiMove.stop();
            turnState.reset();
            gameOver = false;
            for (Button button : btns) {
                button.setGraphic(null);
            }
            board.reset();
            restartButton.setDisable(true);
        });
        for (Button button : btns) {
            button.setOnAction(actionEvent -> {
                Button btn = (Button) actionEvent.getSource();
                int position = Integer.parseInt(btn.getId());
                if (gameOver) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Game Over");
                    alert.setContentText("Game Over! Try to restart the game");
                    alert.show();
                } else {
                    if (turnState.isWaitingForAi()) return;
                    if (board.isFree(position)) {
                        if (!turnState.beginTurn()) return;
                        btn.setGraphic(new ImageView(userMark));
                        board.play(position, USER);
                        checkForWinner();
                        if (!gameOver) {
                            long generation = turnState.getGeneration();
                            pendingAiMove = new PauseTransition(Duration.seconds(0.5));
                            pendingAiMove.setOnFinished(e -> {
                                if (turnState.completeTurn(generation) && !gameOver) makeMoveWithAI();
                            });
                            pendingAiMove.play();
                        }
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Notification");
                        alert.setContentText("This place has already been marked");
                        alert.show();
                    }
                }
            });
        }
    }

    private Image loadMark(String resource) {
        return new Image(getClass().getResource(resource).toExternalForm(), 100, 100, false, false);
    }

    public void checkForWinner() {
        if (gameOver)
            return;
        if (board.isWinner(USER) || board.isWinner(AI) ) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Game Over");
            int winner = board.isWinner(USER) ? USER:AI;
            alert.setContentText("Player " + players.get(winner) + " won");
            alert.show();
            gameOver = true;
            restartButton.setDisable(false);
            }
        if (!gameOver && board.isBoardFull()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Game Over");
            alert.setContentText("It's a draw!");
            alert.show();
            gameOver = true;
            restartButton.setDisable(false);
        }
    }

    // Method to make a move for the AI player
    public void makeMoveWithAI() {
        if (gameOver) return;
        int bestMove = board.bestAiMove();

        // Make the best move found by the AI
        if (bestMove != -1) {
            btns[bestMove].setGraphic(new ImageView(aiMark));
            board.play(bestMove, AI); // Store the best move
            checkForWinner(); // Check if the AI has won
        }
    }
}
