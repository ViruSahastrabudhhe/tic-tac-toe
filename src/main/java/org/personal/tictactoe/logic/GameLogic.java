package org.personal.tictactoe.logic;

import javafx.scene.control.Button;
import org.personal.tictactoe.domain.Player;

import java.util.List;

public class GameLogic {
    private Player winner;

    public GameLogic() {
        this.winner=null;
    }

    public boolean isDraw(List<Button> squares) {
        boolean isDraw = true;

        for (Button btn : squares) {
            if (btn.getText().equals(" ")) {
                isDraw = false;
                break;
            }
        }

        return isDraw;
    }
    public boolean hasWinner(Player player, List<Button> squares) {
        boolean horizontalResults = horizontalResults(player, squares);
        boolean verticalResults = verticalResults(player, squares);
        boolean diagonalResults = diagonalResults(player, squares);

        return horizontalResults || verticalResults || diagonalResults;
    }

    public boolean horizontalResults(Player player, List<Button> squares) {
        boolean isWin = false;

        if (squares.get(0).getText().equals(String.valueOf(player))
            && squares.get(1).getText().equals(squares.get(0).getText())
            && squares.get(2).getText().equals(squares.get(0).getText()))
        {
            isWin=true;
        }

        if (squares.get(3).getText().equals(String.valueOf(player))
            && squares.get(4).getText().equals(squares.get(3).getText())
            && squares.get(5).getText().equals(squares.get(3).getText()))
        {
            isWin=true;

        }

        if (squares.get(6).getText().equals(String.valueOf(player))
            && squares.get(7).getText().equals(squares.get(6).getText())
            && squares.get(8).getText().equals(squares.get(6).getText()))
        {
            isWin=true;
        }

        if (isPlayerWinner(isWin, player)) {
            return isWin;
        }

        return isWin;
    }
    public boolean verticalResults(Player player, List<Button> squares) {
        boolean isWin = false;

        if (squares.get(0).getText().equals(String.valueOf(player))
            && squares.get(3).getText().equals(squares.get(0).getText())
            && squares.get(6).getText().equals(squares.get(0).getText()))
        {
            isWin=true;
        }

        if (squares.get(1).getText().equals(String.valueOf(player))
            && squares.get(4).getText().equals(squares.get(1).getText())
            && squares.get(7).getText().equals(squares.get(1).getText()))
        {
            isWin=true;
        }

        if (squares.get(2).getText().equals(String.valueOf(player))
            && squares.get(5).getText().equals(squares.get(2).getText())
            && squares.get(8).getText().equals(squares.get(2).getText()))
        {
            isWin=true;
        }

        if (isPlayerWinner(isWin, player)) {
            return isWin;
        }

        return isWin;
    }
    public boolean diagonalResults(Player player, List<Button> squares) {
        boolean isWin = false;

        if (squares.get(0).getText().equals(String.valueOf(player))
            && squares.get(4).getText().equals(squares.get(0).getText())
            && squares.get(8).getText().equals(squares.get(0).getText()))
        {
            isWin = true;
        }

        if (squares.get(2).getText().equals(String.valueOf(player))
            && squares.get(4).getText().equals(squares.get(2).getText())
            && squares.get(6).getText().equals(squares.get(2).getText()))
        {
            isWin = true;
        }

        if (isPlayerWinner(isWin, player)) {
            return isWin;
        }

        return isWin;
    }

    private boolean isPlayerWinner(boolean winner, Player player) {
        if (!winner) {
            return false;
        }

        setWinner(player);
        return true;
    }
    private void setWinner(Player player) {
        this.winner=player;
    }
    public Player getWinner() {
        return this.winner;
    }
}
