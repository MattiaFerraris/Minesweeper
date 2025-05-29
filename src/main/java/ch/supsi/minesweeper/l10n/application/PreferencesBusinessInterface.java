package ch.supsi.minesweeper.l10n.application;


import java.util.List;

public interface PreferencesBusinessInterface {

    String getCurrentLanguage();

    int getMinesCount();

    void setCurrentLanguage(String tagLan);

    void setMinesCount(int minesCount);

    Object getPreference(String key);

    void updateProperties();
}
