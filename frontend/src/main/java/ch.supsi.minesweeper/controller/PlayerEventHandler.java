package ch.supsi.minesweeper.controller;

public interface PlayerEventHandler extends EventHandler {

    void moveHandler(int row, int column);
    void flagHandler(int row, int column);

}
