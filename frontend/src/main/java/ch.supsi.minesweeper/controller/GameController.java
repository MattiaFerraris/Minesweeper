package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.application.GameService;
import ch.supsi.minesweeper.view.AlertView;
import ch.supsi.minesweeper.view.DataView;
import javafx.scene.control.ButtonBar;
import javafx.stage.Stage;
import javafx.scene.control.ButtonType;

import java.util.List;

public class GameController implements GameEventHandler, PlayerEventHandler{

    private static GameController myself;

    private GameService gameService;

    private List<DataView> views;

    private AlertView alertView;

    private Stage mainStage;

    private PreferencesController preferencesController;

    private int nBombs;

    private GameController () {
        this.gameService = GameService.getInstance();
    }

    public static GameController getInstance() {
        if (myself == null) {
            myself = new GameController();
        }
        return myself;
    }

    public GameService getGameService() {
        return gameService;
    }

    public void initialize(List<DataView> views, AlertView alertView, PreferencesController preferencesController) {
        this.views = views;
        this.alertView = alertView;
        this.preferencesController = preferencesController;
        nBombs = this.preferencesController.getCurrentMines();
        bombInitializer();
    }

    public void bombInitializer(){
        this.gameService.bombInitializer(nBombs);
    }

    @Override
    public void setStage(Stage mainStage) {
        this.mainStage = mainStage;
    }

    @Override
    public void newGameHandler() {
        // do whatever you must do to start a new game
        this.gameService.newGame(nBombs);
        // then update your views
        this.views.forEach(DataView::update);
    }

    @Override
    public void moveHandler(int row, int column) {
        this.gameService.move(row, column);
        views.forEach(DataView::update);
    }

    @Override
    public void flagHandler(int row, int column) {
        this.gameService.flag(row, column);
        views.forEach(DataView::update);
    }

    @Override
    public void maybeQuitHandler() {
        if (this.gameService.isStarted() && !this.gameService.isGameOver()) {
            ButtonType result = alertView.showQuitConfirmation();
            if (result.getButtonData() == ButtonBar.ButtonData.OK_DONE) {
                quitHandler();
            }
        }
        else{
            quitHandler();
        }
    }

    public void quitHandler() {
        try {
            if (mainStage == null) {
                throw new IllegalStateException("Main stage is not set");
            }
            mainStage.close();
        } catch (Exception e) {
            System.err.println("Errore durante l'uscita dal gioco");
        }
    }
}
