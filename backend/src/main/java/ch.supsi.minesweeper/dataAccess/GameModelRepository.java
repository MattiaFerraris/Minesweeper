package ch.supsi.minesweeper.dataAccess;

import ch.supsi.minesweeper.business.game.GameModel;

import java.io.File;
import java.io.IOException;

public interface GameModelRepository {
    void save(GameModel model, File file) throws IOException;
    GameModel load(File file) throws IOException;
}