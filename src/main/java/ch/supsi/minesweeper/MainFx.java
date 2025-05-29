package ch.supsi.minesweeper;

import ch.supsi.minesweeper.controller.*;
import ch.supsi.minesweeper.controller.info.InfoController;
import ch.supsi.minesweeper.controller.info.InfoEventHandler;
import ch.supsi.minesweeper.controller.persistence.PersistanceEventHandler;
import ch.supsi.minesweeper.controller.persistence.PersistenceController;
import ch.supsi.minesweeper.l10n.application.PreferencesController;
import ch.supsi.minesweeper.l10n.application.TranslationsController;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.view.*;
import ch.supsi.minesweeper.view.info.AboutView;
import ch.supsi.minesweeper.view.info.HelpView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;

public class MainFx extends Application {

    public static final String APP_TITLE = "mine sweeper";

    private static Stage mainStage;

    private final AbstractModel gameModel;
    private final ControlledFxView menuBarView;
    private final ControlledFxView gameBoardView;
    private final UncontrolledFxView userFeedbackView;
    private final AlertView alertView;
    private final AboutView aboutView;
    private final HelpView helpView;
    private final PreferencesView preferencesView;
    private final GameEventHandler gameEventHandler;
    private final PlayerEventHandler playerEventHandler;
    private final PersistanceEventHandler persistanceEventHandler;
    private final InfoEventHandler infoHandler;

    private final PreferencesController userPreferencesController;

    private final TranslationsController translationsController;


    public MainFx() {
        //i18n
        userPreferencesController= PreferencesController.getInstance();
        final int minesCount = Integer.parseInt(userPreferencesController.getPreference("mines-count").toString());
        translationsController= TranslationsController.getInstance();
        // FIXME il translationController non è utilizzato!

        // GAME MODEL
        this.gameModel = GameModel.getInstance(minesCount);

        // VIEWS
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.gameBoardView = GameBoardViewFxml.getInstance();
        this.userFeedbackView = UserFeedbackViewFxml.getInstance();
        this.alertView = AlertView.getInstance();
        this.aboutView = AboutView.getInstance();
        this.helpView = HelpView.getInstance();
        this.preferencesView = PreferencesView.getIstance();


        // CONTROLLERS
        this.gameEventHandler = GameController.getInstance();
        this.playerEventHandler = GameController.getInstance();
        this.persistanceEventHandler = PersistenceController.getInstance();
        this.infoHandler = InfoController.getInstance();

        // SCAFFOLDING of M-V-C
        this.menuBarView.initialize(this.gameEventHandler, this.persistanceEventHandler, this.gameModel);
        this.gameBoardView.initialize(this.playerEventHandler, this.persistanceEventHandler, this.gameModel);
        this.userFeedbackView.initialize(this.gameModel);
        this.helpView.initialize(translationsController);
        this.aboutView.initialize(translationsController);
        this.preferencesView.initialize(userPreferencesController, translationsController);
        GameController.getInstance().initialize(List.of(this.menuBarView, this.gameBoardView, this.userFeedbackView), this.alertView);
        PersistenceController.getInstance().initialize(List.of(this.menuBarView, this.gameBoardView, this.userFeedbackView));
        InfoController.getInstance().initialize(this.aboutView, this.helpView);
        PreferencesController.getInstance().initialize(this.preferencesView);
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

                    gameEventHandler.quitHandler();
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

        gameEventHandler.setStage(primaryStage);
        persistanceEventHandler.setStage(primaryStage);
    }

    public static Stage getStage(){
        return mainStage;
    }


    public static void main(String[] args) {
        launch(args);
    }

}
