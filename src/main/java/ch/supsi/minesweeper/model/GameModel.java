package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;

import java.util.Random;

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static GameModel myself;
    private Cell[][] board;
    private final int rowCount;
    private final int columnCount;
    private boolean Started;
    private boolean gameOver;
    private int NBombs; //can change base of difficulty
    private int nFlagsPossible;

    private GameModel(int rowCount, int columnCount,int NBombs) {
        super();
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.NBombs = NBombs;
        nFlagsPossible=NBombs;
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

    public int getnFlagsPossible() {
        return nFlagsPossible;
    }

    public static GameModel getInstance(Difficulty difficulty) {
        if (myself == null && difficulty!=null) {
            myself = new GameModel(difficulty.getRow(), difficulty.getColumn(), difficulty.getBombs());
        }
        return myself;
    }

    public Cell[][] getBoard() {
        return board;
    }

    private Cell[][] createBoard(int row, int col){
        Cell[][] board = new Cell[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                board[i][j] = new Cell();
                board[i][j].setState(CellState.EMPTY);
                board[i][j].setVisibility(CellVisibility.HIDDEN);
            }
        }
        return board;
    }

    private boolean isOnBoard(int row, int col){
        try {
            // Operazione che non fa nulla
            board[row][col] = board[row][col];
        } catch (Exception e) {
            System.err.println("La cella a cui stai accedendo non esiste!");
            return false;
        }

        return true;
    }

    private void incrementBombsNearby(int row, int col) {
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                // Se la cella non esiste oppure è una bomba skippo
                if(!isOnBoard(i, j) || board[i][j].getState() == CellState.MINE)
                    continue;

                Cell currentCell = board[i][j];
                currentCell.setBombsNearby(currentCell.getBombsNearby() + 1);
            }
        }
    }


    @Override
    public void newGame() {
        // Crea la griglia
        board = createBoard(rowCount, columnCount);


        // Inizializza Random per la posizione delle mine
        Random random = new Random();

        // Contatore per il numero di bombe piazzate
        int bombCount = 0;

        // Piazza esattamente 10 bombe in posizioni casuali
        while (bombCount < NBombs) {
            int row = random.nextInt(rowCount);  // Genera una riga casuale
            int col = random.nextInt(columnCount);  // Genera una colonna casuale

            // Se non c'è già una bomba, piazzala
            if (board[row][col].getState() == CellState.EMPTY) {
                board[row][col].setState(CellState.MINE);// Piazzare una mina
                bombCount++;  // Incrementa il contatore delle bombe

                // Incrementa di 1 il bombsNearby di ogni cella vicina
                incrementBombsNearby(row, col);
            }
        }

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

    //tasto sinistro
    @Override
    public void move(int row, int column) {
        if(!gameOver){//FIXME serve questo controllo? teoricame no ma si rompo
            //se c'è bamdiera o già visibile non faccio nulla
            if(board[row][column].getVisibility() == CellVisibility.FLAG || board[row][column].getVisibility()==CellVisibility.REVEALED)
                return;
            board[row][column].setVisibility(CellVisibility.REVEALED);

            if(board[row][column].getState() == CellState.MINE){
                gameOver = true;
            }else{
                //TODO implementare la logica di scoperta automatica dopo il click
            }
        }
    }

    @Override
    public void flag(int row, int column) {
        if(!gameOver){//FIXME serve questo controllo? teoricame no ma si rompo
            //controllo se posso mettere altre flag e se la cassella non è stata già REVEALED o FLAG
            if (board[row][column].getVisibility() != CellVisibility.FLAG && nFlagsPossible>0 && board[row][column].getVisibility() != CellVisibility.REVEALED) {
                board[row][column].setVisibility(CellVisibility.FLAG);
                nFlagsPossible--;
            } else if(board[row][column].getVisibility()==CellVisibility.FLAG){//se no tolgo
                board[row][column].setVisibility(CellVisibility.HIDDEN);
                nFlagsPossible++;
            }
        }
    }

}
