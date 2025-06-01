package ch.supsi.minesweeper.application.preferences;

import java.util.List;

public interface TraslationsBusinessInterface {

    boolean changeLanguage(String languageTag);

    String translate(String key);

    List<String> getSupportedLanguageTags();
}
