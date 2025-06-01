package ch.supsi.minesweeper.view;


import ch.supsi.minesweeper.application.GameService;
import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistenceEventHandler;
import ch.supsi.minesweeper.controller.TranslationsController;
import javafx.scene.Node;

public interface ControlledFxView extends ControlledView {

    void initialize(EventHandler eventHandler, PersistenceEventHandler persistanceEventHandler, GameService gameService, TranslationsController translationsController);

    Node getNode();
}
