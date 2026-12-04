import exception.TooManyMinesException;

import java.util.Random;

public class MineCamp {
    private Random random = new Random();
    private Cell[][] board;

    public MineCamp(int mines,int height, int width) {
        if (mines > height*width) {
            throw new TooManyMinesException();
        }
        // TODO añadir comprobaciones: minas positivas y altura/anchura minima
        this.board = new Cell[height][width];

        this.placeMines(mines);
        this.placeSafe();
    }

    private void placeSafe() {
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                Cell cell = board[row][column];
                // ES una bomba TODO No lo es, melón
                if (cell != null && cell instanceof CellMine) {
                    flagAdjacents(row,column);
                }
            }
        }
    }

    private void flagAdjacents(int startRow, int startColumn) {
        for (int row = -1; row <=1; row++) {
            for (int column = -1; column <= 1; column++) {
                int destinationRow = startRow + row;
                int destinationColumn = startColumn + column;

                if (destinationRow >= 0
                        && destinationColumn >= 0
                        && destinationRow < board.length
                        && destinationColumn < board[destinationRow].length) {

                    Cell destinationCell = board[destinationRow][destinationColumn];
                    if (destinationCell == null) {
                        board[destinationRow][destinationColumn] = new CellSafe(1);
                        board[destinationRow][destinationColumn].reveal();
                    }
                    else {
                        if (destinationCell instanceof CellSafe) {
                            ((CellSafe) board[destinationRow][destinationColumn]).add();
                        }
                    }
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder boardAsStr = new StringBuilder();

        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                Cell cell = board[row][column];
                if (cell != null)
                   boardAsStr.append(cell);
                else
                    boardAsStr.append(Cell.REVEALED).append(" ").append(Cell.RESET);
            }
            boardAsStr.append("\n");
        }
        return boardAsStr.toString();
    }

    /**
     * Coloca minas en un tablero VACIO!!!!
     * @param mines
     */
    private void placeMines(int mines) {

        for(int i = 0; i < mines; i++) {
            boolean placed = false;
            do {
                int row = random.nextInt(board.length);
                int column = random.nextInt(board[row].length);

                if (board[row][column] == null) {
                    board[row][column] = new CellMine();
                    placed = true;
                    // TODO REMOVE!!!!!
                    board[row][column].reveal();
                }

            } while (!placed);
        }
    }
}
