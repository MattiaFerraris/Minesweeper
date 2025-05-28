package ch.supsi.minesweeper.controller.persistence;

import ch.supsi.minesweeper.controller.EventHandler;
import javafx.stage.Stage;

public interface PersistanceEventHandler extends EventHandler {
    void setStage(Stage stage);
    void save();
    void saveAs();
    void load();
}
