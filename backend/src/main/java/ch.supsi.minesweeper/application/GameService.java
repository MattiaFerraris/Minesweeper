package ch.supsi.minesweeper.application;

import ch.supsi.minesweeper.business.game.AbstractModel;
import ch.supsi.minesweeper.business.cell.Cell;
import ch.supsi.minesweeper.business.game.GameModel;

public class GameService {

    public static GameService myself;

    private GameModel gameModel;

    public GameService() {
        this.gameModel = GameModel.getInstance();
    }

    public void bombInitializer(int nBombs){
        this.gameModel.bombInitializer(nBombs);
    }

    public static GameService getInstance() {
        if(myself == null)
            return new GameService();
        else
            return myself;
    }

    public void newGame(int nBombs) {
        gameModel.newGame(nBombs);
    }

    public void move(int row, int column) {
        gameModel.move(row, column);
    }

    public void flag(int row, int column) {
        gameModel.flag(row, column);
    }

    public AbstractModel getGameModel() {
        return gameModel;
    }

    public boolean isStarted() {
        return gameModel.isStarted();
    }

    public boolean isGameOver() {
        return gameModel.isGameOver();
    }

    public boolean isGameWon() {
        return gameModel.isGameWon();
    }

    public int getnFlags() {
        return gameModel.getnFlags();
    }

    public int getRowCount() {
        return gameModel.getRowCount();
    }

    public int getColCount() {
        return gameModel.getColCount();
    }

    public Cell[][] getBoard() {
        return gameModel.getBoard();
    }

    public void setGameModel(GameModel loaded) {
        this.gameModel = loaded;
    }
}