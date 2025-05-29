package ch.supsi.minesweeper.l10n.application;

import ch.supsi.minesweeper.l10n.business.PreferencesModel;
import ch.supsi.minesweeper.l10n.business.TranslationsModel;

import java.util.List;

public class TranslationsController{

    private static TranslationsController myself;

    private final TraslationsBusinessInterface translationsModel;

    private final PreferencesBusinessInterface preferencesModel;

    protected TranslationsController() {
        this.preferencesModel = PreferencesModel.getInstance();
        this.translationsModel = TranslationsModel.getInstance();
        this.translationsModel.changeLanguage(preferencesModel.getPreference("language-tag").toString());
    }

    public static TranslationsController getInstance() {
        if (myself == null) {
            myself = new TranslationsController();
        }

        return myself;
    }

    public boolean isSupportedLanguageTag(String languageTag) {
        return false;
    }

    public List<String> getTagLanguages(){
        return translationsModel.getSupportedLanguageTags();
    }

    /**
     * Translate the given key
     *
     * @param key
     *
     * @return String
     */
    public String translate(String key) {
        return this.translationsModel.translate(key);
    }

}

