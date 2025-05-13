package ch.supsi.minesweeper.l10n.application;

public interface TraslationsBusinessInterface {

    boolean isSupportedLanguageTag(String languageTag);

    boolean changeLanguage(String languageTag);

    String translate(String key);

}
