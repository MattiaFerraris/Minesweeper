package ch.supsi.minesweeper.l10n.application;

import ch.supsi.minesweeper.l10n.business.PreferencesModel;
import ch.supsi.minesweeper.l10n.business.TranslationsModel;

public class TranslationsController {

    private static TranslationsController myself;

    private final TraslationsBusinessInterface translationsModel;

    private final PreferencesBusinessInterface preferencesModel;

    protected TranslationsController() {
        this.preferencesModel = PreferencesModel.getInstance();
        this.translationsModel = TranslationsModel.getInstance();
        //FIXME non legge dalle preferenze
        this.translationsModel.changeLanguage(preferencesModel.getPreference("locale").toString());
    }

    public static TranslationsController getInstance() {
        if (myself == null) {
            myself = new TranslationsController();
        }

        return myself;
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

