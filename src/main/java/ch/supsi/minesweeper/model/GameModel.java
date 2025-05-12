package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.GameEventHandler;
import ch.supsi.minesweeper.controller.PlayerEventHandler;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class GameModel extends AbstractModel implements Serializable {

    private static final long serialVersionUID = 1L;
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
        return Objects.requireNonNullElseGet(myself, () -> myself = new GameModel(difficulty.getRow(), difficulty.getColumn(), difficulty.getBombs()));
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
       List<Cell> neighbours = new ArrayList<Cell>();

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

    public void newGame() {
        // Crea la griglia
        board = createBoard(rowCount, columnCount);

        // Inizializza Random per la posizione delle mine
        Random random = new Random();

        // Contatore per il numero di bombe piazzate
        int bombCount = 0;
        nFlagsPossible = NBombs;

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

    //tasto sinistro
    public void move(int row, int column) {
        if(!gameOver){//FIXME serve questo controllo? teoricame no ma si rompo
            //se c'è bandiera o già visibile non faccio nulla
            if(board[row][column].getVisibility() == CellVisibility.FLAG || board[row][column].getVisibility()==CellVisibility.REVEALED)
                return;
            board[row][column].setVisibility(CellVisibility.REVEALED);

            if(board[row][column].getState() == CellState.MINE){
                gameOver = true;
            }else{
                autoReveal(row, column);
            }
        }
    }

    //tasto destro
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

    public void save() {
        File dir = new File("saves");
        if (!dir.exists()) dir.mkdirs();

        File file = new File(dir, "autosave.dat");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(this);
            System.out.println("Gioco salvato con successo in: " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public GameModel load(Stage stage) {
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

    public void saveAs(GameModel model, Stage stage) {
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
