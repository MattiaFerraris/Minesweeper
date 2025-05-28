package ch.supsi.minesweeper.model.cell;

import java.io.Serializable;

public enum CellVisibility implements Serializable {
    HIDDEN,
    FLAG,
    REVEALED
}
