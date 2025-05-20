package ch.supsi.minesweeper.preferences.application;

import ch.supsi.minesweeper.preferences.business.PreferencesModel;

public class PreferencesController {

    private static PreferencesController myself;

    private static final PreferencesBusinessInterface preferencesModel = PreferencesModel.getInstance();

    protected PreferencesController() {}

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }

        return myself;
    }

    /**
     * Return the value for the given key
     *
     * @param key
     * @return String
     */
    public Object getPreference(String key) {
        return preferencesModel.getPreference(key);
    }

}
