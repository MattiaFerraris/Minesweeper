package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistanceEventHandler;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.model.GameModel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MenuBarViewFxml implements ControlledFxView {

    private static MenuBarViewFxml myself;

    private GameEventHandler gameEventHandler;
    private PersistanceEventHandler persistanceEventHandler;
    private GameModel gameModel;
    private ResourceBundle labels;

    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu fileMenu;
    @FXML
    private Menu editMenu;
    @FXML
    private Menu helpMenu;

    @FXML
    private MenuItem newMenuItem;
    @FXML
    private MenuItem openMenuItem;
    @FXML
    private MenuItem saveMenuItem;
    @FXML
    private MenuItem saveAsMenuItem;
    @FXML
    private MenuItem quitMenuItem;
    @FXML
    private MenuItem preferencesMenuItem;
    @FXML
    private MenuItem aboutMenuItem;
    @FXML
    private MenuItem helpMenuItem;

    private MenuBarViewFxml() {}

    public static MenuBarViewFxml getInstance() {
        if (myself == null) {
            myself = new MenuBarViewFxml();

            try {
                URL fxmlUrl = MenuBarViewFxml.class.getResource("/menubar.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return myself;
    }

    @Override
    public void initialize(ResourceBundle labels, EventHandler eventHandler, PersistanceEventHandler persistanceEventHandler, AbstractModel model) {
        this.labels = labels;
        this.setLocalizedText();

        this.gameEventHandler = (GameEventHandler) eventHandler;
        this.persistanceEventHandler = persistanceEventHandler;
        this.gameModel = (GameModel) model;

        this.createBehaviour();
    }

    private void setLocalizedText() {
        // Usa TranslationsController per ottenere i testi tradotti
        fileMenu.setText(labels.getString("menu.file"));
        editMenu.setText(labels.getString("menu.edit"));
        helpMenu.setText(labels.getString("menu.help"));

        newMenuItem.setText(labels.getString("menuitem.new"));
        openMenuItem.setText(labels.getString("menuitem.open"));
        saveMenuItem.setText(labels.getString("menuitem.save"));
        saveAsMenuItem.setText(labels.getString("menuitem.saveas"));
        quitMenuItem.setText(labels.getString("menuitem.quit"));
        preferencesMenuItem.setText(labels.getString("menuitem.preferences"));
        aboutMenuItem.setText(labels.getString("menuitem.about"));
        helpMenuItem.setText(labels.getString("menuitem.help"));
    }

    private void createBehaviour() {
        newMenuItem.setOnAction(event -> this.gameEventHandler.newGame());
        saveMenuItem.setOnAction(event -> this.persistanceEventHandler.save());
        saveAsMenuItem.setOnAction(event -> this.persistanceEventHandler.saveAs());
        quitMenuItem.setOnAction(event -> this.gameEventHandler.quit());
        openMenuItem.setOnAction(event -> this.persistanceEventHandler.load());
    }

    @Override
    public Node getNode() {
        return this.menuBar;
    }

    @Override
    public void update() {
        gameModel = GameModel.getInstance();
        updateMenuBar();
        setLocalizedText(); // Aggiorna i testi tradotti quando la vista viene aggiornata
        System.out.println(this.getClass().getSimpleName() + " updated..." + System.currentTimeMillis());
    }

    public void updateMenuBar() {
        if (this.gameModel.isStarted()) {
            newMenuItem.disableProperty().setValue(false);
            if (!this.gameModel.isGameOver()) {
                saveMenuItem.disableProperty().setValue(false);
                saveAsMenuItem.disableProperty().setValue(false);
            } else {
                saveMenuItem.disableProperty().setValue(true);
                saveAsMenuItem.disableProperty().setValue(true);
            }
        }
    }
}