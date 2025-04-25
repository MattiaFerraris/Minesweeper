package ch.supsi.minesweeper.model;

public enum Difficulty {
    LOW(9,9,10),
    MEDIUM(18,18,20),
    HEIGHT(32,32,40);

    private final int row,column,bombs;
    Difficulty(int row,int column,int bombs){
        this.row = row;
        this.column = column;
        this.bombs=bombs;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getBombs() {
        return bombs;
    }
}
