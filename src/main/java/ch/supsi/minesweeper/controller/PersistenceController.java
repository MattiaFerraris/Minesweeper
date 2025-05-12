package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.MainFx;
import ch.supsi.minesweeper.model.Difficulty;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.view.DataView;

import java.util.List;

public class PersistenceController implements PersistanceEventHandler {

    private static PersistenceController myself;

    private GameModel gameModel;

    private List<DataView> views;

    private PersistenceController () {
        this.gameModel = GameModel.getInstance();
    }

    public static PersistenceController getInstance() {
        if (myself == null) {
            myself = new PersistenceController();
        }
        return myself;
    }

    public void initialize(List<DataView> views) {
        this.views = views;
    }


    @Override
    public void save() {
        this.gameModel.save();

        this.views.forEach(DataView::update);
    }

    @Override
    public void saveAs() {
        this.gameModel.saveAs(GameModel.getInstance(), MainFx.getMainStage());

    }

    @Override
    public void load() {
        GameModel loaded = this.gameModel.load(MainFx.getMainStage());
        if (loaded != null) {
            GameModel.setInstance(loaded);
            //aggiorno istanza model di gameController
            GameController.getInstance().setGameModel(loaded);
            gameModel = loaded;
            // eventualmente aggiorna la view
            this.views.forEach(DataView::update);
        }
    }
}
