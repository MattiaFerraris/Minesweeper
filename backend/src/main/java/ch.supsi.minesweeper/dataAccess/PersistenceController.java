package ch.supsi.minesweeper.dataAccess;

import ch.supsi.minesweeper.application.PersistenceService;
import ch.supsi.minesweeper.business.GameModel;
import ch.supsi.minesweeper.dataAccess.JsonGameModelRepository;

import java.io.File;
import java.io.IOException;

public class PersistenceController implements PersistenceService {

    private static PersistenceController myself;
    private final GameModelRepository repository = new JsonGameModelRepository();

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