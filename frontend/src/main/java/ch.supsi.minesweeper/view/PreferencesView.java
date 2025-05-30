package ch.supsi.minesweeper.view;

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

    public static PreferencesView getIstance(){
        if (myself == null) {
            myself = new PreferencesView();
        }
        return myself;
    }

    public void initialize(PreferencesController preferencesController, TranslationsController translationsController) {
        this.preferencesController = preferencesController;
        this.translationsController = translationsController;
    }

    private final Stage stage = new Stage();
    //TODO NON 80 MA FORMULA PER N BOMBE
    private final Slider bombSlider = new Slider(1, 80, 10);
    private final ComboBox<String> languageSelector = new ComboBox<>();
    private final Button saveButton = new Button("Salva");

    public void preferencesView() {
        stage.setTitle("Preferenze");
        stage.initModality(Modality.APPLICATION_MODAL);

        GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setVgap(15);
        root.setHgap(10);

        // Label e slider bombe
        Label bombLabel = new Label("Numero bombe:");
        bombSlider.adjustValue(preferencesController.getCurrentMines());
        bombSlider.setShowTickLabels(true);
        bombSlider.setShowTickMarks(true);
        bombSlider.setMajorTickUnit(10);
        bombSlider.setMinorTickCount(1);
        bombSlider.setBlockIncrement(1);
        bombSlider.setSnapToTicks(true);

        // Label e comboBox lingua
        Label languageLabel = new Label("Lingua:");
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
            System.out.println("Salvato: Bombe = " + bombe + ", Lingua = " + lingua);

            preferencesController.setCurrentLanguage(lingua);
            preferencesController.setCurrentMines(bombe);

            preferencesController.updateProperties();
            stage.close();
        });

        stage.setScene(new Scene(root, 350, 200));
    }

    public void show() {
        preferencesView();
        stage.showAndWait();
    }
}