package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.model.*;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

public class GameBoardViewFxml implements ControlledFxView {

    private static GameBoardViewFxml myself;

    private PlayerEventHandler playerEventHandler;

    private GameModel gameModel;
    private int rows;
    private int cols;

    @FXML
    private GridPane containerPane;

    private Button[][] cells;

    private GameBoardViewFxml() {}

    public static GameBoardViewFxml getInstance() {
        if (myself == null) {
            myself = new GameBoardViewFxml();

            try {
                URL fxmlUrl = GameBoardViewFxml.class.getResource("/gameboard.fxml");
                if (fxmlUrl != null) {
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

    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        this.playerEventHandler = (PlayerEventHandler) eventHandler;
        this.gameModel = (GameModel) model;
        this.rows = gameModel.getRowCount();
        this.cols = gameModel.getColCount();
        this.cells = new Button[rows][cols];
        this.createBehaviour();
    }

    private void createBehaviour() {

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                String cellId = "#cell" + row + col;
                Button cellButton = (Button) containerPane.lookup(cellId);
                cells[row][col] = cellButton;

                int finalRow = row;
                int finalCol = col;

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
    public Node getNode() {
        return this.containerPane;
    }

    @Override
    public void update() {
        // get your data from the model, if needed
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
        Cell[][] bombGrid=gameModel.getBoard();//FIXME è veramente bello? non è meglio passare la roba bho??? :D
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Button cellButton = cells[row][col];

//                if (bombGrid[row][col].getState() == CellState.MINE) {
//                    cellButton.setGraphic(createImageView("/images/bomb.png"));
//                }
                if (bombGrid[row][col].getVisibility() == CellVisibility.REVEALED) {
                    if (bombGrid[row][col].getState() == CellState.MINE) {
                        cellButton.setGraphic(createImageView("/images/bomb.png"));
                    } else if (bombGrid[row][col].getState() == CellState.EMPTY) {
                        cellButton.setGraphic(createImageView("/images/blank.png"));
                    }
                } else if (bombGrid[row][col].getVisibility() == CellVisibility.FLAG) {
                    cellButton.setGraphic(createImageView("/images/flag.png"));
                } else {
                    cellButton.setGraphic(null);
                }


            }
        }
    }


}
