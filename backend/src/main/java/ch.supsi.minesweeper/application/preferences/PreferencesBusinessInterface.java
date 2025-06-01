package ch.supsi.minesweeper.application.preferences;

public interface PreferencesBusinessInterface {

    String getCurrentLanguage();

    int getMinesCount();

    void setCurrentLanguage(String tagLan);

    void setMinesCount(int minesCount);

    Object getPreference(String key);

    void updateProperties();
}
