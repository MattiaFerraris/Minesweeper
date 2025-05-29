package ch.supsi.minesweeper.view.info;

import ch.supsi.minesweeper.l10n.application.TranslationsController;
import javafx.scene.control.Alert;

public class HelpView {

    private static HelpView myself;

    private TranslationsController translationsController;

    public static HelpView getInstance() {
        if (myself == null) {
            myself = new HelpView();
        }
        return myself;
    }

    public void initialize(TranslationsController translationsController){
        this.translationsController = translationsController;
    }

    public void showHelp() {
        Alert helpDialog = new Alert(Alert.AlertType.INFORMATION);
        helpDialog.setTitle(translationsController.translate("menuitem.help"));
        helpDialog.setHeaderText(translationsController.translate("help.header"));
        helpDialog.setContentText(translationsController.translate("help.content"));
        helpDialog.showAndWait();
    }
}
