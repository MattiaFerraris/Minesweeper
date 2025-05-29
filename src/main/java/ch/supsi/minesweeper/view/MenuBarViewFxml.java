package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.info.InfoController;
import ch.supsi.minesweeper.controller.info.InfoEventHandler;
import ch.supsi.minesweeper.controller.persistence.PersistanceEventHandler;
import ch.supsi.minesweeper.l10n.application.PreferencesBusinessInterface;
import ch.supsi.minesweeper.l10n.application.PreferencesController;
import ch.supsi.minesweeper.l10n.application.TraslationsBusinessInterface;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.l10n.application.TranslationsController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

import java.io.IOException;
import java.net.URL;

public class MenuBarViewFxml implements ControlledFxView {

    private static MenuBarViewFxml myself;

    private GameEventHandler gameEventHandler;
    private PersistanceEventHandler persistanceEventHandler;
    private GameModel gameModel;
    private InfoEventHandler infoHandler;
    private TranslationsController translationsController;
    private PreferencesController preferencesController;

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
    public void initialize(EventHandler eventHandler, PersistanceEventHandler persistanceEventHandler, AbstractModel model) {
        this.gameEventHandler = (GameEventHandler) eventHandler;
        this.persistanceEventHandler = persistanceEventHandler;
        this.gameModel = (GameModel) model;
        this.translationsController = TranslationsController.getInstance();
        this.preferencesController = PreferencesController.getInstance();
        this.infoHandler = InfoController.getInstance();
        this.createBehaviour();
        this.setLocalizedText();
    }

    private void setLocalizedText() {
        // Usa TranslationsController per ottenere i testi tradotti
        fileMenu.setText(translationsController.translate("menu.file"));
        editMenu.setText(translationsController.translate("menu.edit"));
        helpMenu.setText(translationsController.translate("menu.help"));

        newMenuItem.setText(translationsController.translate("menuitem.new"));
        openMenuItem.setText(translationsController.translate("menuitem.open"));
        saveMenuItem.setText(translationsController.translate("menuitem.save"));
        saveAsMenuItem.setText(translationsController.translate("menuitem.saveas"));
        quitMenuItem.setText(translationsController.translate("menuitem.quit"));
        preferencesMenuItem.setText(translationsController.translate("menuitem.preferences"));
        aboutMenuItem.setText(translationsController.translate("menuitem.about"));
        helpMenuItem.setText(translationsController.translate("menuitem.help"));
    }

    private void createBehaviour() {
        newMenuItem.setOnAction(event -> this.gameEventHandler.newGameHandler());
        saveMenuItem.setOnAction(event -> this.persistanceEventHandler.save());
        saveAsMenuItem.setOnAction(event -> this.persistanceEventHandler.saveAs());
        quitMenuItem.setOnAction(event -> this.gameEventHandler.maybeQuitHandler());
        openMenuItem.setOnAction(event -> this.persistanceEventHandler.load());
        aboutMenuItem.setOnAction(event -> this.infoHandler.showAbout());
        helpMenuItem.setOnAction(event -> this.infoHandler.showHelp());
        preferencesMenuItem.setOnAction(event -> this.preferencesController.showPreferences());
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