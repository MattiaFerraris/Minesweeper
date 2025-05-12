package ch.supsi.minesweeper.view;


import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistanceEventHandler;
import ch.supsi.minesweeper.model.AbstractModel;
import javafx.scene.Node;

public interface ControlledFxView extends ControlledView {

    void initialize(EventHandler eventHandler, PersistanceEventHandler persistanceEventHandler, AbstractModel model);

    Node getNode();

}
