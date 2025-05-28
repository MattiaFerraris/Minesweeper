package ch.supsi.minesweeper.view.info;

import ch.supsi.minesweeper.l10n.application.TranslationsController;
import javafx.scene.control.Alert;

public class AboutView {

    private static AboutView myself;

    private final TranslationsController translationsController = TranslationsController.getInstance();

    public static AboutView getInstance() {
        if (myself == null) {
            myself = new AboutView();
        }
        return myself;
    }

    public void showAbout(){
        Alert aboutDialog = new Alert(Alert.AlertType.INFORMATION);
        aboutDialog.setTitle(translationsController.translate("menuitem.about"));
        aboutDialog.setHeaderText(translationsController.translate("about.header"));
        aboutDialog.setContentText(translationsController.translate("about.content"));
        aboutDialog.showAndWait();
    }

}