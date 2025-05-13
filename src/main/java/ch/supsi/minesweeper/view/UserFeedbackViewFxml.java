package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.GameModel;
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
import java.util.Locale;
import java.util.ResourceBundle;

public class UserFeedbackViewFxml implements UncontrolledFxView {

    private static UserFeedbackViewFxml myself;

    private GameModel gameModel;
    private ResourceBundle bundle; // Aggiunto per il supporto multilingue

    @FXML
    private ScrollPane containerPane;

    @FXML
    private Text userFeedbackBar;

    private UserFeedbackViewFxml() {
    }

    public static UserFeedbackViewFxml getInstance(Locale language) {
        if (myself == null) {
            myself = new UserFeedbackViewFxml();

            try {
                URL fxmlUrl = UserFeedbackViewFxml.class.getResource("/userfeedbackbar.fxml");
                if (fxmlUrl != null) {
                    myself.bundle = ResourceBundle.getBundle("i18n.labels", language);
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl, myself.bundle);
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
    public void initialize(AbstractModel model) {
        this.gameModel = (GameModel) model;
    }

    @Override
    public Node getNode() {
        return this.containerPane;
    }

    @Override
    public void update() {
        gameModel = GameModel.getInstance();

        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", bundle.getLocale());
        Date date = new Date(System.currentTimeMillis());

        //FIXME non credo serva sepre stampare updated ecc....
        this.userFeedbackBar.setText(" updated..." + dateFormat.format(date));

        //Info
        updateStatistics();
    }

    public void updateStatistics() {
        if (!gameModel.isGameOver()) {
            this.userFeedbackBar.setText(bundle.getString("feedback.remaining") + ": " + gameModel.getnFlagsPossible());
        } else {
            this.userFeedbackBar.setText(bundle.getString("feedback.lose") + " | " + bundle.getString("feedback.newgame"));
        }
    }
}