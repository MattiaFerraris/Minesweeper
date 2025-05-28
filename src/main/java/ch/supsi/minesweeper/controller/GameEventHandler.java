package ch.supsi.minesweeper.controller;

import javafx.stage.Stage;

public interface GameEventHandler extends EventHandler {

    void setStage(Stage stage);

    void newGameHandler();

    void maybeQuitHandler();

    void quitHandler();

}
