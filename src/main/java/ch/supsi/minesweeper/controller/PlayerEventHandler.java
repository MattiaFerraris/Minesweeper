package ch.supsi.minesweeper.controller;

public interface PlayerEventHandler extends EventHandler {

    void move(int row, int column);
    void flag(int row, int column);

    // add all the relevant missing behaviours
    // ...

}
