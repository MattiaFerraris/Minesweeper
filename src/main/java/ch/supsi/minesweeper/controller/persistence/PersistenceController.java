package ch.supsi.minesweeper.controller.persistence;

import ch.supsi.minesweeper.MainFx;
import ch.supsi.minesweeper.controller.GameController;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.model.repo.GameModelRepository;
import ch.supsi.minesweeper.model.repo.JsonGameModelRepository;
import ch.supsi.minesweeper.view.DataView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class PersistenceController implements PersistanceEventHandler {

    private static PersistenceController myself;

    private GameModel gameModel;

    private List<DataView> views;

    private final GameModelRepository repository = new JsonGameModelRepository();

    private Stage mainStage;

    @Override
    public void setStage(Stage mainStage) {
        this.mainStage = mainStage;
    }

    private PersistenceController () {
        this.gameModel = GameModel.getInstance();
    }

    public static PersistenceController getInstance() {
        if (myself == null) {
            myself = new PersistenceController();
        }
        return myself;
    }

    public void initialize(List<DataView> views) {
        this.views = views;
    }

    @Override
    public void save() {
        File file = new File("saves/autosave.json");
        try {
            repository.save(gameModel, file);
            this.views.forEach(DataView::update);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void saveAs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salva come...");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON", "*.json"));
        fileChooser.setInitialDirectory(new File("saves"));

        File file = fileChooser.showSaveDialog(mainStage);
        if (file != null) {
            try {
                repository.save(gameModel, file);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void load() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Apri partita salvata");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON", "*.json"));
        fileChooser.setInitialDirectory(new File("saves"));

        File file = fileChooser.showOpenDialog(mainStage);
        if (file != null && file.exists()) {
            try {
                GameModel loaded = repository.load(file);
                GameModel.setInstance(loaded);
                GameController.getInstance().setGameModel(loaded);
                gameModel = loaded;
                this.views.forEach(DataView::update);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
