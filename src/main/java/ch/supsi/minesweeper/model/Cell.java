package ch.supsi.minesweeper.model;

public final class Cell {
    private CellState state;
    private CellVisibility visibility;

    public CellState getState() {
        return state;
    }

    public CellVisibility getVisibility() {
        return visibility;
    }

    public void setState(CellState state) {
        this.state = state;
    }

    public void setVisibility(CellVisibility visibility) {
        this.visibility = visibility;
    }
}
