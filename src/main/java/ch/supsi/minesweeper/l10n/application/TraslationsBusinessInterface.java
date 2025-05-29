package ch.supsi.minesweeper.l10n.application;

import java.util.List;

public interface TraslationsBusinessInterface {

    boolean isSupportedLanguageTag(String languageTag);

    boolean changeLanguage(String languageTag);

    String translate(String key);

    List<String> getSupportedLanguageTags();
}
