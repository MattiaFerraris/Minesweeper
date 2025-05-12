package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.model.GameModel;

import java.io.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class GamePersistence{

    private static final String SAVE_PATH = "saves/savegame.dat";

    public static void save(GameModel model) {
        File dir = new File("saves");
        if (!dir.exists()) dir.mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_PATH))) {
            oos.writeObject(model);
            System.out.println("Gioco salvato con successo.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static GameModel loadWithChooser(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Apri partita salvata");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("File di salvataggio", "*.dat"));

        fileChooser.setInitialDirectory(new File("saves"));

        File file = fileChooser.showOpenDialog(stage);
        if (file == null || !file.exists()) {
            System.out.println("Nessun salvataggio selezionato.");
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (GameModel) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void saveAs(GameModel model, Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salva partita con nome...");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("File di salvataggio", "*.dat"));

        // cartella predefinita
        fileChooser.setInitialDirectory(new File("saves"));

        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(model);
                System.out.println("Gioco salvato come: " + file.getName());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}