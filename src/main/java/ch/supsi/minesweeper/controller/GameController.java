package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.model.Difficulty;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.model.GamePersistence;
import ch.supsi.minesweeper.view.DataView;
import javafx.application.Platform;

import java.util.List;

public class GameController implements GameEventHandler, PlayerEventHandler, UIEventHandler {

    private static GameController myself;

    private GameModel gameModel;

    private List<DataView> views;

    private GameController () {
        this.gameModel = GameModel.getInstance(Difficulty.LOW);
    }

    public static GameController getInstance() {
        if (myself == null) {
            myself = new GameController();
        }
        return myself;
    }

    public void initialize(List<DataView> views) {
        this.views = views;
    }

    @Override
    public void newGame() {
        // do whatever you must do to start a new game
        gameModel.newGame();
        // then update your views
        this.views.forEach(DataView::update);
    }

    @Override
    public void save() {
        // save the game
        GamePersistence.save(gameModel);
        // then update your views
        this.views.forEach(DataView::update);
    }

    @Override
    public void load() {
        GameModel loaded = GamePersistence.load();
        if (loaded != null) {
            GameModel.setInstance(loaded);
            gameModel = loaded;
            // eventualmente aggiorna la view
            this.views.forEach(DataView::update);
        }
    }


    @Override
    public void quit() {
        Platform.exit();
    }

    @Override
    public void move(int row, int column) {
        if(!this.gameModel.isStarted()){
            this.newGame();
        }
        this.gameModel.move(row, column);
        views.forEach(DataView::update);
    }

    @Override
    public void flag(int row, int column) {
        if(this.gameModel.isStarted() && !this.gameModel.isGameOver()){
            this.gameModel.flag(row, column);
            views.forEach(DataView::update);
        }
    }


}
