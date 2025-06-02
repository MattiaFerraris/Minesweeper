package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.application.PersistenceService;
import ch.supsi.minesweeper.business.game.GameModel;
import ch.supsi.minesweeper.view.DataView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

public class PersistenceUIController implements PersistenceEventHandler {

    private static PersistenceUIController myself;
    private  PersistenceService persistenceService;
    private List<DataView> views;
    private Stage mainStage;

    private PersistenceUIController() {
    }

    public static PersistenceUIController getInstance() {
        if (myself == null) {
            myself = new PersistenceUIController();
        }
        return myself;
    }

    @Override
    public void initialize(List<DataView> views, PersistenceService persistenceService) {
        this.views = views;
        this.persistenceService = persistenceService;
    }


    public void save() {
        File dir = new File("backend/saves");
        if (!dir.exists()) {
            dir.mkdirs(); // crea cartella se non esiste
        }

        File file = new File(dir, "autosave.json");
        persistenceService.save((GameModel) GameController.getInstance().getGameService().getGameModel(), file);
        views.forEach(DataView::update);
    }

    public void saveAs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salva come...");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON", "*.json"));

        File defaultDir = new File("backend/saves");
        if (defaultDir.exists() && defaultDir.isDirectory()) {
            fileChooser.setInitialDirectory(defaultDir);
        } else {
            fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
        }

        File file = fileChooser.showSaveDialog(mainStage);
        if (file != null) {
            persistenceService.save((GameModel) GameController.getInstance().getGameService().getGameModel(), file);
        }
    }

    public void load() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Apri partita salvata");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON", "*.json"));

        File defaultDir = new File("backend/saves");
        if (defaultDir.exists() && defaultDir.isDirectory()) {
            fileChooser.setInitialDirectory(defaultDir);
        } else {
            fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
        }

        File file = fileChooser.showOpenDialog(mainStage);
        if (file != null && file.exists()) {
            GameModel loaded = persistenceService.load(file);
            if (loaded != null) {
                GameController.getInstance().getGameService().setGameModel(loaded);
                GameController.getInstance().bombInitializer();
                views.forEach(DataView::update);
            }
        }
    }

    @Override
    public void setStage(Stage primaryStage) {
        this.mainStage = primaryStage;
    }
}