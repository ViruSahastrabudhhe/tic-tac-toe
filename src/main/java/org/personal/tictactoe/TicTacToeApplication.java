package org.personal.tictactoe;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import org.personal.tictactoe.ui.GameView;

public class TicTacToeApplication extends Application {
    private GameView gameView;

    public static void main(String[] args) {
        launch(args);
    }

    public TicTacToeApplication() {
        this.gameView = new GameView();
    }

    @Override
    public void start(Stage stage) {
        GridPane layout = new GridPane();

        layout.add(gameView.getView(), 0, 0);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20,20,20,20));

        Scene scene = new Scene(layout);

        stage.setTitle("Tic Tac Toe");
        stage.setScene(scene);
        stage.show();
    }
}
