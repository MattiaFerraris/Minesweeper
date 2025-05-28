package ch.supsi.minesweeper.controller.info;

import ch.supsi.minesweeper.controller.EventHandler;

public interface InfoHandler extends EventHandler {
    void showAbout();
    void showHelp();
}
