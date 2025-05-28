package ch.supsi.minesweeper.model.repo;

import ch.supsi.minesweeper.model.GameModel;

import java.io.File;
import java.io.IOException;

public interface GameModelRepository {
    void save(GameModel model, File file) throws IOException;
    GameModel load(File file) throws IOException;
}