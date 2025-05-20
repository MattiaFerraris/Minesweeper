package ch.supsi.minesweeper.view;


import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistanceEventHandler;
import ch.supsi.minesweeper.model.AbstractModel;
import javafx.scene.Node;

import java.util.ResourceBundle;

public interface ControlledFxView extends ControlledView {

    void initialize(ResourceBundle labels, EventHandler eventHandler, PersistanceEventHandler persistanceEventHandler, AbstractModel model);

    Node getNode();

}
