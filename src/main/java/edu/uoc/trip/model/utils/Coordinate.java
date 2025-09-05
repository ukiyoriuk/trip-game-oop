package edu.uoc.trip.model.utils;

public class Coordinate {

    private int row;
    private int column;

    public Coordinate (int row, int column) {
        this.setRow(row);
        this.setColumn(column);
    }

    public int getRow () {
        return this.row;
    }

    private void setRow (int row) {
        this.row = row;
    }

    public int getColumn () {
        return this.column;
    }

    private void setColumn (int column) {
        this.column = column;
    }

    @Override
    public boolean equals (Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }

        Coordinate coordinate = (Coordinate) obj;

        return coordinate.getColumn() == this.getColumn() && coordinate.getRow() == this.getRow();
    }

    @Override
    public int hashCode () {
        final int prime = 31;
        int result = 1;
        result = prime * result + getRow();
        result = prime * result + getColumn();
        return result;
    }

    @Override
    public String toString () {
        return "(" + getRow() + "," + getColumn() + ")";
    }
}
