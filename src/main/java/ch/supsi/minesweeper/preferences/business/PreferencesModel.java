package ch.supsi.minesweeper.preferences.business;

import ch.supsi.minesweeper.preferences.application.PreferencesBusinessInterface;
import ch.supsi.minesweeper.preferences.dataAccess.PreferencesPropertiesDataAccess;

import java.util.Properties;

public class PreferencesModel implements PreferencesBusinessInterface {

    private static PreferencesModel myself;

    private static final PreferencesDataAccessInterface preferencesDao = PreferencesPropertiesDataAccess.getInstance();

    private final Properties userPreferences;

    protected PreferencesModel() {
        this.userPreferences = preferencesDao.getPreferences();
    }

    public static PreferencesModel getInstance() {
        if (myself == null) {
            myself = new PreferencesModel();
        }

        return myself;
    }

    @Override
    public Object getPreference(String key) {
        if (key == null || key.isEmpty()) {
            return null;
        }

        if (userPreferences == null) {
            return null;
        }

        return userPreferences.get(key);
    }

}
