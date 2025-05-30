package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.controller.TranslationsController;
import ch.supsi.minesweeper.view.infoView.AboutView;
import ch.supsi.minesweeper.view.infoView.HelpView;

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
