package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private boolean[][] board;

    private GameModel() {
        super();
    }

    public boolean[][] getBoard() {
        return board;
    }

    public static GameModel getInstance() {
        if (myself == null) {
            myself = new GameModel();
        }
        return myself;
    }

    @Override
    public void newGame() {
        board = new boolean[9][9];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length ; j++) {
                if(i == j)
                    board[i][j] = true;
                else
                    board[i][j] = false;
            }
        }
    }

    @Override
    public void save() {

    }

    @Override
    public void move() {
        return;
    }

    // add all the relevant missing behaviours
    // ...

}
