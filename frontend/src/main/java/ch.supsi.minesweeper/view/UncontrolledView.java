package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.application.GameService;

public interface UncontrolledView extends DataView {

    void initialize(GameService gameService);

}
