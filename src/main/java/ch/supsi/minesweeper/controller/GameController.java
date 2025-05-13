package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.MainFx;
import ch.supsi.minesweeper.model.Difficulty;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.view.DataView;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

import java.util.List;

//TODO credo che sia meglio creare un'altro/altri controller per gestire Exit e Persistence

public class GameController implements GameEventHandler, PlayerEventHandler{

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

    public void setGameModel(GameModel gameModel) {
        this.gameModel = gameModel;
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
    public void move(int row, int column) {
        this.gameModel.move(row, column);
        views.forEach(DataView::update);
    }

    @Override
    public void flag(int row, int column) {
        this.gameModel.flag(row, column);
        views.forEach(DataView::update);
    }

    @Override
    public void quit() {
        //Platform.exit(); non usare
        //controllo se la partita è in corso
        //nel caso quido tutti gli stages
    }
}
