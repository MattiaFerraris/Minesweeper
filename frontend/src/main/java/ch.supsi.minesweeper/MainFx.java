package ch.supsi.minesweeper;

import ch.supsi.minesweeper.application.GameService;
import ch.supsi.minesweeper.application.PersistenceService;

import ch.supsi.minesweeper.application.preferences.PreferencesBusinessInterface;
import ch.supsi.minesweeper.application.preferences.TraslationsBusinessInterface;
import ch.supsi.minesweeper.business.preferences.PreferencesModel;
import ch.supsi.minesweeper.business.preferences.TranslationsModel;
import ch.supsi.minesweeper.controller.GameController;
import ch.supsi.minesweeper.controller.InfoController;
import ch.supsi.minesweeper.controller.PersistenceEventHandler;
import ch.supsi.minesweeper.controller.PersistenceUIController;
import ch.supsi.minesweeper.controller.PreferencesController;
import ch.supsi.minesweeper.controller.TranslationsController;

import ch.supsi.minesweeper.application.PersistenceController;

import ch.supsi.minesweeper.view.*;
import ch.supsi.minesweeper.view.infoView.HelpView;
import ch.supsi.minesweeper.view.infoView.AboutView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;

public class MainFx extends Application {

    public static final String APP_TITLE = "mine sweeper";

    private static Stage mainStage;

    private final GameService gameService;
    private final ControlledFxView menuBarView;
    private final ControlledFxView gameBoardView;
    private final UncontrolledFxView userFeedbackView;
    private final AlertView alertView;
    private final AboutView aboutView;
    private final HelpView helpView;
    private final PreferencesView preferencesView;
    private final PreferencesBusinessInterface preferencesBusinessInterface;
    private final TraslationsBusinessInterface traslationsBusinessInterface;
    private final GameController gameController;
    private final PersistenceEventHandler persistenceController;
    private final InfoController infoController;
    private final PreferencesController preferencesController;
    private final TranslationsController translationsController;

    public MainFx() {
        // Inizializza il repository per la persistenza
        PersistenceService persistenceService = PersistenceController.getInstance();

        // Inizializza i servizi del backend
        this.gameService = GameService.getInstance();
        this.preferencesBusinessInterface = PreferencesModel.getInstance();
        this.traslationsBusinessInterface = TranslationsModel.getInstance();


        // Inizializza i controller del frontend
        this.preferencesController = PreferencesController.getInstance();
        this.translationsController = TranslationsController.getInstance();

        // Inizializza le viste
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.gameBoardView = GameBoardViewFxml.getInstance();
        this.userFeedbackView = UserFeedbackViewFxml.getInstance();
        this.alertView = AlertView.getInstance();
        this.aboutView = AboutView.getInstance();
        this.helpView = HelpView.getInstance();
        this.preferencesView = PreferencesView.getIstance();

        // Inizializza i controller
        this.gameController = GameController.getInstance();
        this.persistenceController = PersistenceUIController.getInstance();
        this.infoController = InfoController.getInstance();

        // Configura l'MVC
        translationsController.initialize(preferencesBusinessInterface, traslationsBusinessInterface);
        preferencesController.initialize(preferencesView, preferencesBusinessInterface);
        infoController.initialize(aboutView, helpView);
        persistenceController.initialize(List.of((DataView) menuBarView, (DataView) gameBoardView, (DataView) userFeedbackView), mainStage, persistenceService);
        gameController.initialize(List.of(menuBarView, gameBoardView, userFeedbackView), alertView, preferencesController);

        this.alertView.initialize(translationsController);
        this.menuBarView.initialize(gameController, persistenceController, gameService, translationsController);
        this.gameBoardView.initialize(gameController, persistenceController, gameService, translationsController);
        this.userFeedbackView.initialize(gameService);
        this.helpView.initialize(translationsController);
        this.aboutView.initialize(translationsController);
        this.preferencesView.initialize(preferencesController, translationsController, gameService);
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

                    gameController.maybeQuitHandler();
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

        gameController.setStage(primaryStage);
        persistenceController.setStage(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}