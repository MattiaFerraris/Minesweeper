package ch.supsi.minesweeper.application;

import ch.supsi.minesweeper.business.game.GameModel;

import java.io.File;

public interface PersistenceService {
    void save(GameModel gameModel, File file);
    GameModel load(File file);
}