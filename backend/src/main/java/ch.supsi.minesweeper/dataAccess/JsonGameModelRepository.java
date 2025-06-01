package ch.supsi.minesweeper.dataAccess;

import ch.supsi.minesweeper.business.GameModelRepositoryAccess;
import ch.supsi.minesweeper.business.game.GameModel;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonGameModelRepository implements GameModelRepositoryAccess {
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void save(GameModel model, File file) throws IOException {
        mapper.writeValue(file, model);
    }

    @Override
    public GameModel load(File file) throws IOException {
        GameModel model = mapper.readValue(file, GameModel.class);
        GameModel.setInstance(model);
        return model;
    }
}