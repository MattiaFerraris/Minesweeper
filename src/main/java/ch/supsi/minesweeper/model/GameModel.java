package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import javafx.scene.control.Cell;

import java.util.Random;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private CellState[][] board;
    private final int rowCount;
    private final int columnCount;
    private boolean Started;
    private boolean gameOver;
    private int NBombs = 10;

    private GameModel() {
        super();
        rowCount = 9;
        columnCount = 9;
    }

    public CellState[][] getBoard() {
        return board;
    }

    public int getRowCount() {
        return rowCount;
    }

    public boolean isStarted() {
        return Started;
    }

    public int getColCount() {
        return columnCount;
    }

    public int getNBombs() {
        return NBombs;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public static GameModel getInstance() {
        if (myself == null) {
            myself = new GameModel();
        }
        return myself;
    }

    @Override
    public void newGame() {
        // Crea la griglia
        board = new CellState[rowCount][columnCount];

        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                board[i][j] = CellState.EMPTY;
            }
        }

        // Inizializza Random per la posizione delle mine
        Random random = new Random();

        // Contatore per il numero di bombe piazzate
        int bombCount = 0;

        // Piazza esattamente 10 bombe in posizioni casuali
        while (bombCount < NBombs) {
            int row = random.nextInt(rowCount);  // Genera una riga casuale
            int col = random.nextInt(columnCount);  // Genera una colonna casuale

            // Se non c'è già una bomba, piazzala
            if (board[row][col] == CellState.EMPTY) {
                board[row][col] = CellState.MINE;  // Piazzare una mina
                bombCount++;  // Incrementa il contatore delle bombe
            }
        }

        NBombs = 10;

        Started = true;
        gameOver = false;
    }

    @Override
    public void save() {
    }

    @Override
    public void quit() {
        // il model non gestisce la chiusura dell'applicazione
    }

    @Override
    public void move(int row, int column) {
        if(board[row][column] == CellState.MINE){
            gameOver = true;
        }else{
            //logica di gioco per capire quali caselle sono libere o no
        }
    }

    @Override
    public void flag(int row, int column) {
        if (NBombs > 0) {
            if (!(board[row][column] == CellState.FLAG)) {
                board[row][column] = CellState.FLAG;
                NBombs--;
            }
            else{
                board[row][column] = CellState.EMPTY;
                NBombs++;
            }
        }
    }



    // add all the relevant missing behaviours
    // ...

}
