package ch.supsi.minesweeper.model.cell;

import java.io.Serializable;

public final class Cell implements Serializable {
    private CellState state;
    private CellVisibility visibility;
    private int bombsNearby;

    public CellState getState() {
        return state;
    }

    public CellVisibility getVisibility() {
        return visibility;
    }

    public int getBombsNearby() {
        return bombsNearby;
    }

    public void setState(CellState state) {
        this.state = state;
    }

    public void setVisibility(CellVisibility visibility) {
        this.visibility = visibility;
    }

    public void setBombsNearby(int bombsNearby) {
        if(bombsNearby < 0 || bombsNearby > 8){
            System.err.println("Number of bombs nearby must be between 0 and 8");
            return;
        }

        this.bombsNearby = bombsNearby;
    }
}
