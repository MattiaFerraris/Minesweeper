package ch.supsi.minesweeper.application;

import ch.supsi.minesweeper.business.PreferencesModel;
import ch.supsi.minesweeper.business.TranslationsModel;

public class SettingsService {

    private final PreferencesModel preferencesModel;
    private final TranslationsModel translationsModel;

    public SettingsService(PreferencesModel preferencesModel, TranslationsModel translationsModel) {
        this.preferencesModel = preferencesModel;
        this.translationsModel = translationsModel;
    }

    public PreferencesModel getPreferencesModel() {
        return preferencesModel;
    }

    public TranslationsModel getTranslationsModel() {
        return translationsModel;
    }

}