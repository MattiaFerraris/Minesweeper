package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistanceEventHandler;
import ch.supsi.minesweeper.model.AbstractModel;

import java.util.ResourceBundle;

public interface ControlledView extends DataView {

    void initialize(ResourceBundle labels, EventHandler eventHandler, PersistanceEventHandler persistanceEventHandler, AbstractModel model);

}
