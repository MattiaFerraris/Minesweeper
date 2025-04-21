package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;

import java.util.Random;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private boolean[][] board;
    private int rowCount;
    private int columnCount;
    private boolean isStarted;

    private GameModel() {
        super();
        rowCount = 9;
        columnCount = 9;
    }

    public boolean[][] getBoard() {
        return board;
    }

    public int getRowCount() {
        return rowCount;
    }

    public boolean isStarted() {
        return isStarted;
    }

    public int getColCount() {
        return columnCount;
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
        board = new boolean[rowCount][columnCount];

        // Inizializza Random per la posizione delle mine
        Random random = new Random();

        // Contatore per il numero di bombe piazzate
        int bombCount = 0;

        // Piazza esattamente 9 bombe in posizioni casuali
        while (bombCount < 9) {
            int row = random.nextInt(rowCount);  // Genera una riga casuale
            int col = random.nextInt(columnCount);  // Genera una colonna casuale

            // Se non c'è già una bomba, piazzala
            if (!board[row][col]) {
                board[row][col] = true;  // Piazzare una mina
                bombCount++;  // Incrementa il contatore delle bombe
            }
        }

        isStarted = true;
    }

    @Override
    public void save() {
    }

    @Override
    public void move(int row, int column) {
        if(board[row][column]){
            System.out.println("HAI PERSO");
        }else{
            //logica di gioco per capire quali caselle sono libere o no
        }
        return;
    }



    // add all the relevant missing behaviours
    // ...

}
