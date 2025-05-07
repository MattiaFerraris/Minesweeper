package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.model.GameModel;

import java.io.*;

public class GamePersistence {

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

    public static GameModel load() {
        File file = new File(SAVE_PATH);
        if (!file.exists()) {
            System.out.println("Nessun salvataggio trovato.");
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_PATH))) {
            return (GameModel) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}