package edu.uoc.trip.model.cells;

public class RotatableCell extends Cell implements Rotatable {

    public RotatableCell(int row, int column, CellType type) {
        super(row, column, type);
    }

    public boolean isMovable() {
        return false;
    }

    public boolean isRotatable() {
        return true;
    }

    @Override
    public void rotate() {
        if (getType() == CellType.ROTATABLE_HORIZONTAL) {
            setType(CellType.ROTATABLE_VERTICAL);
        } else if (getType() == CellType.ROTATABLE_VERTICAL) {
            setType(CellType.ROTATABLE_HORIZONTAL);
        } else if (getType() == CellType.BOTTOM_LEFT) {
            setType(CellType.TOP_LEFT);
        } else if (getType() == CellType.TOP_LEFT) {
            setType(CellType.TOP_RIGHT);
        } else if (getType() == CellType.TOP_RIGHT) {
            setType(CellType.BOTTOM_RIGHT);
        } else if (getType() == CellType.BOTTOM_RIGHT) {
            setType(CellType.BOTTOM_LEFT);
        }
    }
}
