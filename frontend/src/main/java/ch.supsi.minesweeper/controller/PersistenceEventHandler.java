package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.application.PersistenceService;
import ch.supsi.minesweeper.view.DataView;
import javafx.stage.Stage;

import java.util.List;

public interface PersistenceEventHandler extends EventHandler {
    void initialize(List<DataView> views, Stage mainStage, PersistenceService persistenceService);
    void save();
    void saveAs();
    void load();

    void setStage(Stage primaryStage);
}
