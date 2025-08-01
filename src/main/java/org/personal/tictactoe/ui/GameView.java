package org.personal.tictactoe.ui;

import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import org.personal.tictactoe.domain.Player;
import org.personal.tictactoe.logic.GameLogic;

import java.util.List;
import java.util.ArrayList;

public class GameView {

    private Player currentPlayer;
    private final GameLogic logic;
    private final List<Button> squares;
    private final Label turnIndicator;

    public GameView() {
        this.currentPlayer=Player.X;
        this.logic=new GameLogic();
        this.squares=new ArrayList<>();
        this.turnIndicator=new Label("Turn: " + this.currentPlayer);
        this.turnIndicator.setFont(Font.font("Monospaced", 40));
    }

    public Parent getView() {
        GridPane squaresGrid = new GridPane();
        GridPane gameGrid = new GridPane();

        Button resetButton = new Button("Reset");

        for (int row = 0; row<3; row++) {
            for (int col = 0; col<3; col++) {
                Button newButton = new Button(" ");
                newButton.setFont(Font.font("Monospaced", 40));
                squaresGrid.add(newButton, col, row);
                squares.add(newButton);
            }
        }

        resetButton.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                resetSquares();
            }
        });

        for (Button square : squares) {
            square.setOnMouseClicked(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent mouseEvent) {
                    if (!square.getText().equals(" ")) {
                        return;
                    }

                    square.setText(String.valueOf(currentPlayer));

                    if (logic.hasWinner(currentPlayer, squares)) {
                        turnIndicator.setText("Winner: " + logic.getWinner() + "!");
                        disableSquares();
                        return;
                    }
                    if (logic.isDraw(squares)) {
                        disableSquares();
                        turnIndicator.setText("Draw!");
                        return;
                    }

                    if (String.valueOf(currentPlayer).equals("X")) {
                        currentPlayer=Player.O;
                    } else {
                        currentPlayer=Player.X;
                    }

                    turnIndicator.setText("Turn: " + currentPlayer);
                }
            });
        }

        squaresGrid.setAlignment(Pos.CENTER);
        squaresGrid.setVgap(10);
        squaresGrid.setHgap(10);

        gameGrid.add(resetButton, 0, 0);
        gameGrid.add(turnIndicator, 0, 1);
        gameGrid.add(squaresGrid, 0, 2);
        gameGrid.setAlignment(Pos.CENTER);
        gameGrid.setVgap(20);

        return gameGrid;
    }

    private void disableSquares() {
        for (Button square : squares) {
            square.setDisable(true);
        }
    }
    private void resetSquares() {
        for (Button square : squares) {
            square.setText(" ");
            square.setDisable(false);
        }

        currentPlayer = Player.X;
        turnIndicator.setText("Turn: " + currentPlayer);
    }
}
