package ch.supsi.minesweeper.business;

import java.util.Properties;

public interface PreferencesDataAccessInterface {

    Properties getPreferences();
    void updatePreferences();
}
