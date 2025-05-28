package ch.supsi.minesweeper.model;

public interface PlayerEvent {
    void move(int row, int column);
    void flag(int row, int column);
}
