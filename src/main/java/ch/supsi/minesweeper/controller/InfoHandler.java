package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.l10n.application.TranslationsController;
import javafx.scene.control.Alert;

public class InfoHandler implements EventHandler{

    public static InfoHandler myself;

    public static InfoHandler getInstance() {
        if (myself == null) {
            myself = new InfoHandler();
        }
        return myself;
    }

    private final TranslationsController translationsController;

    public InfoHandler() {
        this.translationsController = TranslationsController.getInstance();
    }

    //TODO spostare questo in una view
    public void showAbout() {
        Alert aboutDialog = new Alert(Alert.AlertType.INFORMATION);
        aboutDialog.setTitle(translationsController.translate("menuitem.about"));
        aboutDialog.setHeaderText(translationsController.translate("about.header"));
        aboutDialog.setContentText(translationsController.translate("about.content"));
        aboutDialog.showAndWait();
    }

    //TODO anche questo da spostare in una view
    public void showHelp() {
        Alert helpDialog = new Alert(Alert.AlertType.INFORMATION);
        helpDialog.setTitle(translationsController.translate("menuitem.help"));
        helpDialog.setHeaderText(translationsController.translate("help.header"));
        helpDialog.setContentText(translationsController.translate("help.content"));
        helpDialog.showAndWait();
    }

}
