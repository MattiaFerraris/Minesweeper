package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.application.GameService;
import ch.supsi.minesweeper.controller.PreferencesController;
import ch.supsi.minesweeper.controller.TranslationsController;
import ch.supsi.minesweeper.view.infoView.AboutView;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PreferencesView {

    public static PreferencesView myself;
    private PreferencesController preferencesController;
    private TranslationsController translationsController;
    private GameService gameService;
    int maxBombs;


    public static PreferencesView getIstance(){
        if (myself == null) {
            myself = new PreferencesView();
        }
        return myself;
    }

    public void initialize(PreferencesController preferencesController, TranslationsController translationsController, GameService gameService) {
        this.preferencesController = preferencesController;
        this.translationsController = translationsController;
        this.gameService = gameService;

        maxBombs = this.gameService.getRowCount() * this.gameService.getColCount() - 1;
        bombSlider = new Slider(1, maxBombs, preferencesController.getCurrentMines());
        saveButton = new Button(translationsController.translate("preferences.button"));

        preferencesView();
    }

    private final Stage stage = new Stage();
    private Slider bombSlider;
    private final ComboBox<String> languageSelector = new ComboBox<>();
    private Button saveButton;

    public void preferencesView() {
        stage.setTitle(translationsController.translate("preferences.title"));
        stage.initModality(Modality.APPLICATION_MODAL);

        GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setVgap(15);
        root.setHgap(10);

        // Label e slider bombe
        Label bombLabel = new Label(translationsController.translate("preferences.slider"));
        bombSlider.adjustValue(preferencesController.getCurrentMines());
        bombSlider.setShowTickLabels(true);
        bombSlider.setShowTickMarks(true);
        bombSlider.setMajorTickUnit(10);
        bombSlider.setMinorTickCount(1);
        bombSlider.setBlockIncrement(1);
        bombSlider.setSnapToTicks(true);

        // Label e comboBox lingua
        Label languageLabel = new Label(translationsController.translate("preferences.box"));
        languageSelector.getItems().addAll(translationsController.getTagLanguages());
        languageSelector.setValue(preferencesController.getCurrentLanguage()); // valore predefinito

        // Posizionamento nel GridPane
        root.add(bombLabel, 0, 0);
        root.add(bombSlider, 1, 0);
        root.add(languageLabel, 0, 1);
        root.add(languageSelector, 1, 1);
        root.add(saveButton, 1, 2);

        // Listener sul bottone Salva
        saveButton.setOnAction(e -> {
            int bombe = (int) bombSlider.getValue();
            String lingua = languageSelector.getValue();

            preferencesController.setCurrentLanguage(lingua);
            preferencesController.setCurrentMines(bombe);

            preferencesController.updateProperties();
            stage.close();
        });

        stage.setScene(new Scene(root, 350, 200));
    }

    public void show(){
        stage.showAndWait();
    }
}