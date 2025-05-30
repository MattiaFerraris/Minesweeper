package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.controller.EventHandler;

public interface InfoEventHandler extends EventHandler {
    void showAbout();
    void showHelp();
}
