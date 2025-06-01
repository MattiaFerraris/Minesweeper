package ch.supsi.minesweeper.application;

import ch.supsi.minesweeper.business.game.GameModel;
import ch.supsi.minesweeper.business.GameModelRepositoryAccess;
import ch.supsi.minesweeper.dataAccess.JsonGameModelRepository;

import java.io.File;
import java.io.IOException;

public class PersistenceController implements PersistenceService {

    private static PersistenceController myself;
    private final GameModelRepositoryAccess repository = new JsonGameModelRepository();

    private PersistenceController() {
    }

    public static PersistenceController getInstance() {
        if (myself == null) {
            myself = new PersistenceController();
        }
        return myself;
    }

    @Override
    public void save(GameModel gameModel, File file) {
        try {
            repository.save(gameModel, file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public GameModel load(File file) {
        try {
            return file.exists() ? repository.load(file) : null;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

    }
}