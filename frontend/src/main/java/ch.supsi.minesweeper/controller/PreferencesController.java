package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.application.preferences.PreferencesBusinessInterface;
import ch.supsi.minesweeper.business.preferences.PreferencesModel;
import ch.supsi.minesweeper.view.PreferencesView;

public class PreferencesController {

    private static PreferencesController myself;

    private PreferencesBusinessInterface preferencesModel;

    private PreferencesView preferencesView;

    protected PreferencesController() {
    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }

        return myself;
    }

    public void initialize(PreferencesView preferencesView, PreferencesBusinessInterface preferencesModel){
        this.preferencesView = preferencesView;
        this.preferencesModel = preferencesModel;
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
