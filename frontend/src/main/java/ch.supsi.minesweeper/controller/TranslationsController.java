package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.application.preferences.PreferencesBusinessInterface;
import ch.supsi.minesweeper.application.preferences.TraslationsBusinessInterface;
import ch.supsi.minesweeper.business.preferences.PreferencesModel;
import ch.supsi.minesweeper.business.preferences.TranslationsModel;

import java.util.List;

public class TranslationsController{

    private static TranslationsController myself;

    private TraslationsBusinessInterface translationsModel;

    private PreferencesBusinessInterface preferencesModel;

    protected TranslationsController() {}

    public void initialize(PreferencesBusinessInterface preferencesModel, TraslationsBusinessInterface translationsModel){
        this.preferencesModel = preferencesModel;
        this.translationsModel = translationsModel;
        this.translationsModel.changeLanguage(this.preferencesModel.getPreference("language-tag").toString());
    }

    public static TranslationsController getInstance() {
        if (myself == null) {
            myself = new TranslationsController();
        }

        return myself;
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

