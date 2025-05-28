package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.model.cell.Cell;
import ch.supsi.minesweeper.model.cell.CellState;
import ch.supsi.minesweeper.model.cell.CellVisibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GameModel extends AbstractModel implements PlayerEvent, GameEvent{

    private static GameModel myself;
    private Cell[][] board;
    private final int rowCount = 9;
    private final int columnCount = 9;
    private boolean started;
    private boolean gameOver;
    private boolean gameWon;
    private int nBombs; //can change base of difficulty
    private int nFlagsPossible;

    private GameModel(int nBombs) {
        super();
        this.nBombs = nBombs;
        nFlagsPossible=nBombs;
    }

    public GameModel() {
        // Costruttore vuoto richiesto da Jackson
    }

    public int getRowCount() {
        return rowCount;
    }

    public boolean isStarted() {
        return started;
    }

    public int getColCount() {
        return columnCount;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getnFlagsPossible() {
        return nFlagsPossible;
    }

    public boolean isGameWon() {
        return gameWon;
    }

    public void setGameWon(boolean gameWon) {
        this.gameWon = gameWon;
    }

    //TODO da rivedere
    public static GameModel getInstance(Difficulty difficulty) {
        return Objects.requireNonNullElseGet(myself, () -> myself = new GameModel(difficulty.getBombs()));
    }

    public static GameModel getInstance() {
        return myself;
    }

    public static void setInstance(GameModel model) {
        myself = model;
    }

    public Cell[][] getBoard() {
        return board;
    }

    public int getNBombs() {
        return nBombs;
    }

    public void setNBombs(int nBombs) {
        this.nBombs = nBombs;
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

    private List<Cell> getNeighbours(int row, int col) {
       List<Cell> neighbours = new ArrayList<>();

       // Celle vicine sopra
       if(isOnBoard(row - 1, col - 1))
           neighbours.add(board[row - 1][col - 1]);

       if(isOnBoard(row - 1, col))
           neighbours.add(board[row - 1][col]);

       if (isOnBoard(row - 1, col + 1))
           neighbours.add(board[row - 1][col + 1]);

        // Celle vicine sotto
        if(isOnBoard(row + 1, col - 1))
            neighbours.add(board[row + 1][col - 1]);

        if(isOnBoard(row + 1, col))
            neighbours.add(board[row + 1][col]);

        if (isOnBoard(row + 1, col + 1))
            neighbours.add(board[row + 1][col + 1]);

        //Celle a sx e a dx
        if(isOnBoard(row, col - 1))
            neighbours.add(board[row][col - 1]);

        if(isOnBoard(row, col + 1))
            neighbours.add(board[row][col + 1]);

        return neighbours;
    }

    private void incrementBombsNearby(int row, int col) {
        List<Cell> neighbours = getNeighbours(row, col);
        for (Cell neighbour : neighbours) {
            neighbour.setBombsNearby(neighbour.getBombsNearby() + 1);
        }
    }

    private void autoReveal(int row, int col){
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                // Se la cella è scoperta, vuota(non bomba) e non è un numero
                if(board[i][j].getVisibility() == CellVisibility.REVEALED && board[i][j].getState() == CellState.EMPTY && board[i][j].getBombsNearby() == 0){
                    List<Cell> neighbours = getNeighbours(i, j);
                    for (Cell neighbour : neighbours) {
                        if(neighbour.getVisibility() == CellVisibility.HIDDEN){
                            neighbour.setVisibility(CellVisibility.REVEALED);
                            // Chiamata ricorsiva
                            autoReveal(i, j);
                        }
                    }
                }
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
        nFlagsPossible = nBombs;

        // Piazza esattamente 10 bombe in posizioni casuali
        while (bombCount < nBombs) {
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

        started = true;
        gameOver = false;
    }

    private void checkWin() {
        // Controlla se tutte le celle non-mine sono state scoperte
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                Cell cell = board[i][j];
                // Se una cella non è una mina e non è stata scoperta, non abbiamo ancora vinto
                if (cell.getState() != CellState.MINE && cell.getVisibility() != CellVisibility.REVEALED) {
                    return;
                }
            }
        }

        // Se arriviamo qui, tutte le celle non-mine sono state scoperte
        gameOver = true;
        gameWon = true;
    }

    //tasto sinistro
    @Override
    public void move(int row, int column) {
        // Se c'è bandiera o già visibile non faccio nulla
        if (board[row][column].getVisibility() == CellVisibility.FLAG || board[row][column].getVisibility() == CellVisibility.REVEALED) {
            return;
        }

        board[row][column].setVisibility(CellVisibility.REVEALED);

        if (board[row][column].getState() == CellState.MINE) {
            gameOver = true;
            gameWon = false; // Sconfitta
        } else {
            autoReveal(row, column);
            checkWin(); // Controlla la vittoria dopo ogni mossa
        }
    }

    //tasto destro
    @Override
    public void flag(int row, int column) {
        //controllo se posso mettere altre flag e se la cassella non è stata già REVEALED o FLAG
        if (board[row][column].getVisibility() != CellVisibility.FLAG && board[row][column].getVisibility() != CellVisibility.REVEALED) {
            board[row][column].setVisibility(CellVisibility.FLAG);
            nFlagsPossible--;
        } else if(board[row][column].getVisibility()==CellVisibility.FLAG){//se no tolgo
            board[row][column].setVisibility(CellVisibility.HIDDEN);
            nFlagsPossible++;
        }
    }
}
