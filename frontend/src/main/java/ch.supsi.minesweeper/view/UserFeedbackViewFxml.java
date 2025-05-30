package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.application.GameService;
import ch.supsi.minesweeper.business.GameModel;
import ch.supsi.minesweeper.controller.TranslationsController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.text.Text;

import java.io.IOException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UserFeedbackViewFxml implements UncontrolledFxView {

    private static UserFeedbackViewFxml myself;

    private GameService gameService;
    private TranslationsController translationsController;

    @FXML
    private ScrollPane containerPane;

    @FXML
    private Text userFeedbackBar;

    private UserFeedbackViewFxml() {}

    public static UserFeedbackViewFxml getInstance() {
        if (myself == null) {
            myself = new UserFeedbackViewFxml();

            try {
                URL fxmlUrl = UserFeedbackViewFxml.class.getResource("/userfeedbackbar.fxml");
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
    public void initialize(GameService gameService) {
        this.gameService = gameService;
        this.translationsController = TranslationsController.getInstance();
    }

    @Override
    public Node getNode() {
        return this.containerPane;
    }

    @Override
    public void update() {
        gameService = GameService.getInstance();

        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        Date date = new Date(System.currentTimeMillis());

        //FIXME non credo serva sepre stampare updated ecc....
        this.userFeedbackBar.setText(" updated..." + dateFormat.format(date));

        //Info
        updateStatistics();
    }

    public void updateStatistics() {
        if (!gameService.isGameOver()) {
            this.userFeedbackBar.setText(translationsController.translate("feedback.remaining") + ": " + gameService.getnFlags());
        } else if (gameService.isGameWon()) {
            this.userFeedbackBar.setText(translationsController.translate("feedback.win") + " | " + translationsController.translate("feedback.newgame"));
        }else{
            this.userFeedbackBar.setText(translationsController.translate("feedback.lose") + " | " + translationsController.translate("feedback.newgame"));
        }
    }
}