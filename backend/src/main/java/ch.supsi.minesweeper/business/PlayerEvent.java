package ch.supsi.minesweeper.business;

public interface PlayerEvent {
    void move(int row, int column);
    void flag(int row, int column);
}
