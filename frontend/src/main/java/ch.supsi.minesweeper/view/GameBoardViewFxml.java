package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.application.GameService;
import ch.supsi.minesweeper.business.cell.Cell;
import ch.supsi.minesweeper.business.cell.CellState;
import ch.supsi.minesweeper.business.cell.CellVisibility;
import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.controller.PersistenceEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import ch.supsi.minesweeper.controller.TranslationsController;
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
import java.util.Objects;

public class GameBoardViewFxml implements ControlledFxView {

    private static GameBoardViewFxml myself;
    private PlayerEventHandler playerEventHandler;
    private GameService gameService;
    private TranslationsController translationsController; // Aggiunto TranslationsController

    private int rows;
    private int cols;

    @FXML
    private GridPane containerPane;

    private Button[][] cells;

    private GameBoardViewFxml() {}

    public static GameBoardViewFxml getInstance() { // Rimosso il parametro Locale, non necessario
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
                        case PRIMARY -> playerEventHandler.moveHandler(finalRow, finalCol);
                        case SECONDARY -> playerEventHandler.flagHandler(finalRow, finalCol);
                    }
                });
            }
        }
    }

    @Override
    public void initialize(EventHandler eventHandler, PersistenceEventHandler persistanceEventHandler, GameService gameService) {
        this.playerEventHandler = (PlayerEventHandler) eventHandler;
        this.gameService = gameService;
        this.translationsController = TranslationsController.getInstance(); // Inizializza il TranslationsController
        this.rows = gameService.getRowCount();
        this.cols = gameService.getColCount();
        this.cells = new Button[rows][cols];
        this.createBehaviour();
    }

    @Override
    public Node getNode() {
        return this.containerPane;
    }

    @Override
    public void update() {
        gameService = GameService.getInstance();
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

    public void updateBoard() {
        Cell[][] bombGrid = gameService.getBoard();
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
                cellButton.setDisable(gameService.isGameOver());
                if(gameService.isGameWon())
                    cellButton.setDisable(gameService.isGameWon());
            }
        }
    }

    private void selectNumberOfNearbyBombs(int row, int col, Button cellButton) {
        switch (gameService.getBoard()[row][col].getBombsNearby()) {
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