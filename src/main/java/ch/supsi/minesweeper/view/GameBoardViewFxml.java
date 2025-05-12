package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistanceEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import ch.supsi.minesweeper.model.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

public class GameBoardViewFxml implements ControlledFxView {

    private static GameBoardViewFxml myself;
    private PlayerEventHandler playerEventHandler;
    private GameModel gameModel;
    private ResourceBundle bundle;

    private int rows;
    private int cols;

    @FXML
    private GridPane containerPane;

    private Button[][] cells;

    private GameBoardViewFxml() {}

    public static GameBoardViewFxml getInstance(Locale language) {
        if (myself == null) {
            myself = new GameBoardViewFxml();

            try {
                URL fxmlUrl = GameBoardViewFxml.class.getResource("/gameboard.fxml");
                if (fxmlUrl != null) {
                    myself.bundle=ResourceBundle.getBundle("i18n.labels", language);
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }


    private void createBehaviour() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                String cellId = "#cell" + row + col;
                Button cellButton = (Button) containerPane.lookup(cellId);
                cells[row][col] = cellButton;

                int finalRow = row;
                int finalCol = col;

                cellButton.setDisable(true);

                cellButton.setOnMouseClicked(event -> {
                    switch (event.getButton()) {
                        case PRIMARY -> playerEventHandler.move(finalRow, finalCol);
                        case SECONDARY -> playerEventHandler.flag(finalRow, finalCol);
                    }
                });
            }
        }
    }

    @Override
    public void initialize(EventHandler eventHandler, PersistanceEventHandler persistanceEventHandler, AbstractModel model) {
        this.playerEventHandler = (PlayerEventHandler) eventHandler;
        this.gameModel = (GameModel) model;
        this.rows = gameModel.getRowCount();
        this.cols = gameModel.getColCount();
        this.cells = new Button[rows][cols];
        this.createBehaviour();
    }

    @Override
    public Node getNode() {
        return this.containerPane;
    }

    @Override
    public void update() {
        // get your data from the model, if needed
        gameModel = GameModel.getInstance();

        // then update this view here
        updateBoard();

        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        Date date = new Date(System.currentTimeMillis());
        System.out.println(this.getClass().getSimpleName() + " updated..." + dateFormat.format(date));
    }

    private ImageView createImageView(String path) {
        Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream(path)));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(24);
        imageView.setFitHeight(24);
        return imageView;
    }

    public void updateBoard(){
        Cell[][] bombGrid=gameModel.getBoard();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Button cellButton = cells[row][col];

                if (bombGrid[row][col].getVisibility() == CellVisibility.REVEALED) {
                    if (bombGrid[row][col].getState() == CellState.MINE) {
                        cellButton.setGraphic(createImageView("/images/bomb.png"));
                    } else if (bombGrid[row][col].getState() == CellState.EMPTY) {
                        selectNumberOfNearbyBombs(row, col, cellButton);
                    }
                } else if (bombGrid[row][col].getVisibility() == CellVisibility.FLAG) {
                    cellButton.setGraphic(createImageView("/images/Minesweeper_flag.png"));
                } else {
                    cellButton.setGraphic(createImageView("/images/Minesweeper_unopened_square.png"));
                }
                cellButton.setDisable(gameModel.isGameOver());
            }
        }
    }

    private void selectNumberOfNearbyBombs(int row, int col, Button cellButton) {
        switch(gameModel.getBoard()[row][col].getBombsNearby()){
            case 0:
                cellButton.setGraphic(createImageView("/images/Minesweeper_0.png"));
                break;

            case 1:
                cellButton.setGraphic(createImageView("/images/Minesweeper_1.png"));
                break;

            case 2:
                cellButton.setGraphic(createImageView("/images/Minesweeper_2.png"));
                break;

            case 3:
                cellButton.setGraphic(createImageView("/images/Minesweeper_3.png"));
                break;

            case 4:
                cellButton.setGraphic(createImageView("/images/Minesweeper_4.png"));
                break;

            case 5:
                cellButton.setGraphic(createImageView("/images/Minesweeper_5.png"));
                break;

            case 6:
                cellButton.setGraphic(createImageView("/images/Minesweeper_6.png"));
                break;

            case 7:
                cellButton.setGraphic(createImageView("/images/Minesweeper_7.png"));
                break;

            case 8:
                cellButton.setGraphic(createImageView("/images/Minesweeper_8.png"));
                break;
        }
    }


}
