package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.l10n.application.TranslationsController;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ButtonBar;

public class AlertView {

    private static AlertView myself;

    private final TranslationsController translationsController = TranslationsController.getInstance();

    public static AlertView getInstance() {
        if (myself == null) {
            myself = new AlertView();
        }
        return myself;
    }

    public ButtonType showQuitConfirmation() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(translationsController.translate("quit.confirm.title"));
        alert.setHeaderText(translationsController.translate("quit.confirm.header"));
        alert.setContentText(translationsController.translate("quit.confirm.content"));

        alert.getButtonTypes().setAll(
                new ButtonType(translationsController.translate("quit.confirm.yes"), ButtonBar.ButtonData.OK_DONE),
                new ButtonType(translationsController.translate("quit.confirm.no"), ButtonBar.ButtonData.CANCEL_CLOSE)
        );

        return alert.showAndWait().orElse(ButtonType.CANCEL);
    }
}