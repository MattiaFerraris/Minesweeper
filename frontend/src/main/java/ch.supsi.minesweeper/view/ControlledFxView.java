package ch.supsi.minesweeper.view;


import ch.supsi.minesweeper.application.GameService;
import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistenceEventHandler;
import ch.supsi.minesweeper.business.AbstractModel;
import javafx.scene.Node;

public interface ControlledFxView extends ControlledView {

    void initialize(EventHandler eventHandler, PersistenceEventHandler persistanceEventHandler, GameService gameService);

    Node getNode();
}
