package ch.supsi.minesweeper.controller.info;

import ch.supsi.minesweeper.l10n.application.TranslationsController;
import ch.supsi.minesweeper.view.info.AboutView;
import ch.supsi.minesweeper.view.info.HelpView;

public class InfoController implements InfoEventHandler {

    public static InfoController myself;

    private AboutView aboutView;
    private HelpView helpView;

    public static InfoController getInstance() {
        if (myself == null) {
            myself = new InfoController();
        }
        return myself;
    }

    public void initialize(AboutView aboutView, HelpView helpView){
        this.aboutView = aboutView;
        this.helpView = helpView;
    }

    private final TranslationsController translationsController;

    public InfoController() {
        this.translationsController = TranslationsController.getInstance();
    }

    @Override
    public void showAbout() {
        aboutView.showAbout();
    }

    @Override
    public void showHelp() {
        helpView.showHelp();
    }

}
