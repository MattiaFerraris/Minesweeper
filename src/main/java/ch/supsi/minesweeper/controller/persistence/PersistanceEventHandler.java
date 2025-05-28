package ch.supsi.minesweeper.controller.persistence;

import ch.supsi.minesweeper.controller.EventHandler;

public interface PersistanceEventHandler extends EventHandler {
    void save();
    void saveAs();
    void load();
}
