package ch.supsi.minesweeper.controller;

import javafx.stage.Stage;

public interface GameEventHandler extends EventHandler {

    void setStage(Stage stage);

    void newGame();

    void maybeQuit();

    void quit();

    // add all the relevant missing behaviours
    // ...

}
