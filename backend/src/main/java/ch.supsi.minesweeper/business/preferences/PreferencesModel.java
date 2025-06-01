package ch.supsi.minesweeper.business.preferences;

import ch.supsi.minesweeper.application.preferences.PreferencesBusinessInterface;
import ch.supsi.minesweeper.dataAccess.preferences.PreferencesPropertiesDataAccess;

import java.util.Properties;

public class PreferencesModel implements PreferencesBusinessInterface {

    private static PreferencesModel myself;

    private final PreferencesDataAccessInterface preferencesDao;

    private final Properties userPreferences;


    protected PreferencesModel() {
        this.preferencesDao = PreferencesPropertiesDataAccess.getInstance();
        this.userPreferences = preferencesDao.getPreferences();
    }

    public static PreferencesModel getInstance() {
        if (myself == null) {
            myself = new PreferencesModel();
        }

        return myself;
    }

    @Override
    public String getCurrentLanguage() {
        return userPreferences.getProperty("language-tag");
    }

    @Override
    public int getMinesCount() {
        return Integer.parseInt(userPreferences.getProperty("mines-count"));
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

    @Override
    public void updateProperties() {
        preferencesDao.updatePreferences();
    }


    @Override
    public void setMinesCount(int minesCount){
        this.userPreferences.setProperty("mines-count", String.valueOf(minesCount));
    }

    @Override
    public void setCurrentLanguage(String tagLan){
        this.userPreferences.setProperty("language-tag", String.valueOf(tagLan));
    }

}
