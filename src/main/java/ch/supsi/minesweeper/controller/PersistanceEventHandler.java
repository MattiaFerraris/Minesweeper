package ch.supsi.minesweeper.controller;

public interface PersistanceEventHandler extends EventHandler{
    void save();
    void saveAs();
    void load();
}
