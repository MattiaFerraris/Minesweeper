package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.model.AbstractModel;

import java.util.ResourceBundle;

public interface UncontrolledView extends DataView {

    void initialize(ResourceBundle labels, AbstractModel model);

}
