public class Coordinate {
    private int row;
    private int column;
    public Coordinate(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    @Override
    public String toString() {
        return "(" + this.row + "," + this.column + ")";

    }

    @Override
    public boolean equals(Object obj) {
        Coordinate coordinate = (Coordinate) obj;
        return coordinate.getRow() == this.row && coordinate.getColumn() == this.getColumn();
    }
}
