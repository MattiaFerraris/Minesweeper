package ch.supsi.minesweeper.business.preferences;

import java.util.Properties;

public interface PreferencesDataAccessInterface {

    Properties getPreferences();
    void updatePreferences();
}
