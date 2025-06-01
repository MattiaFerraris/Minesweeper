package ch.supsi.minesweeper.business;

import ch.supsi.minesweeper.business.game.GameModel;

import java.io.File;
import java.io.IOException;

public interface GameModelRepositoryAccess {
    void save(GameModel model, File file) throws IOException;
    GameModel load(File file) throws IOException;
}