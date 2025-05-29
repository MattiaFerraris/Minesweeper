package ch.supsi.minesweeper.l10n.application;

import ch.supsi.minesweeper.l10n.business.PreferencesDataAccessInterface;
import ch.supsi.minesweeper.l10n.business.PreferencesModel;
import ch.supsi.minesweeper.view.PreferencesView;

import java.util.List;

public class PreferencesController {

    private static PreferencesController myself;

    private final PreferencesBusinessInterface preferencesModel;

    private PreferencesView preferencesView;

    protected PreferencesController() {
        this.preferencesModel = PreferencesModel.getInstance();
    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }

        return myself;
    }

    public void initialize(PreferencesView preferencesView){
        this.preferencesView = preferencesView;
    }

    public String getCurrentLanguage() {
        return preferencesModel.getCurrentLanguage();
    }

    public int getCurrentMines() {
        return preferencesModel.getMinesCount();
    }

    public void setCurrentLanguage(String tagLan) {
        preferencesModel.setCurrentLanguage(tagLan);
    }

    public void setCurrentMines(int minesCount) {
        preferencesModel.setMinesCount(minesCount);
    }

    /**
     * Return the value for the given key
     *
     * @param key
     * @return String
     */
    public Object getPreference(String key) {
        return this.preferencesModel.getPreference(key);
    }

    public void showPreferences() {
        preferencesView.show();
    }

    public void updateProperties() {
        preferencesModel.updateProperties();
    }
}
