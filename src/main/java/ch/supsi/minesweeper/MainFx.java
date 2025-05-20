package ch.supsi.minesweeper;

import ch.supsi.minesweeper.controller.*;
import ch.supsi.minesweeper.preferences.application.PreferencesController;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class MainFx extends Application {

    private final PreferencesController userPreferencesController;

    public static final String APP_TITLE = "Mine Sweeper";

    private static Stage mainStage;

    private final AbstractModel gameModel;
    private final ControlledFxView menuBarView;
    private final ControlledFxView gameBoardView;
    private final UncontrolledFxView userFeedbackView;
    private final GameEventHandler gameEventHandler;
    private final PlayerEventHandler playerEventHandler;
    private final PersistanceEventHandler persistanceEventHandler;

    private final ResourceBundle labels;

    public MainFx() {
        // PREFERENCES
        userPreferencesController= PreferencesController.getInstance();
        String languageTag = userPreferencesController.getPreference("language-tag").toString();
        String minesCount = userPreferencesController.getPreference("mines-count").toString();

        labels = ResourceBundle.getBundle("i18n.labels", Locale.forLanguageTag(languageTag));

        // GAME MODEL
        this.gameModel = GameModel.getInstance(Integer.parseInt(minesCount));

        // VIEWS
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.gameBoardView = GameBoardViewFxml.getInstance();
        this.userFeedbackView = UserFeedbackViewFxml.getInstance();

        // CONTROLLERS
        this.gameEventHandler = GameController.getInstance();
        this.playerEventHandler = GameController.getInstance();
        this.persistanceEventHandler = PersistenceController.getInstance();

        // SCAFFOLDING of M-V-C
        this.menuBarView.initialize(labels, this.gameEventHandler, this.persistanceEventHandler, this.gameModel);
        this.gameBoardView.initialize(labels, this.playerEventHandler, this.persistanceEventHandler, this.gameModel);
        this.userFeedbackView.initialize(labels, this.gameModel);
        GameController.getInstance().initialize(List.of(this.menuBarView, this.gameBoardView, this.userFeedbackView));
        PersistenceController.getInstance().initialize(List.of(this.menuBarView, this.gameBoardView, this.userFeedbackView));
    }

    @Override
    public void start(Stage primaryStage) {
        // handle the main window close request
        // in real life, this event should not be dealt with here!
        // it should actually be delegated to a suitable ExitController!
        primaryStage.setOnCloseRequest(
                windowEvent -> {
                    // consume the window event (the main window would be closed otherwise no matter what)
                    windowEvent.consume();

                    // quit the app
                    // replace this hard close
                    // by delegating the work to a suitable controller
                    primaryStage.close();
                }
        );

        // SCAFFOLDING OF MAIN PANE
        BorderPane mainBorderPane = new BorderPane();
        mainBorderPane.setTop(this.menuBarView.getNode());
        mainBorderPane.setCenter(this.gameBoardView.getNode());
        mainBorderPane.setBottom(this.userFeedbackView.getNode());

        // SCENE
        Scene scene = new Scene(mainBorderPane);

        // PRIMARY STAGE
        primaryStage.setTitle(MainFx.APP_TITLE);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.toFront();
        primaryStage.show();

        MainFx.mainStage = primaryStage;
    }

    public static Stage getMainStage() {
        return mainStage;
    }

    public static void main(String[] args) {
        launch(args);
    }

}
