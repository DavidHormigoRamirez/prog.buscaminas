import exception.TooManyMinesException;

import java.util.Random;

public class MineCamp {
    private Random random = new Random();
    private Cell[][] board;
    private boolean revealed;


    public MineCamp(int mines,int height, int width,boolean revealed) {
        if (mines > height*width) {
            throw new TooManyMinesException();
        }
        // TODO añadir comprobaciones: minas positivas y altura/anchura minima
        this.board = new Cell[height][width];
        this.revealed = revealed;

        this.placeMines(mines);
        this.placeSafe();
    }

    private void placeSafe() {
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {

                Cell cell = board[row][column];
                if (cell == null) {
                    board[row][column] = new CellSafe(0);
            
                } else {
                    // Si la celda es distinta de nula o
                    if (cell instanceof CellMine) {
                        flagAdjacents(row,column);
                    }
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
                        // TODO REMOVE
                        if (revealed)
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
            if (row == 0) {
                for (int column = 0; column < board[row].length; column++) {
                    boardAsStr.append(" ").append(column).append(" ");
                }
                boardAsStr.append("\n");
            }
            for (int column = 0; column < board[row].length; column++) {
                Cell cell = board[row][column];
                if (cell != null)
                   boardAsStr.append(cell);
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
                    if (revealed)
                        board[row][column].reveal();
                }

            } while (!placed);
        }
    }

    public void toggleFlag(int row, int column) {

        if (row < 0 || column < 0 || row >= board.length || column >= board[row].length) {
            throw new IndexOutOfBoundsException();
        }

        this.board[row][column].toggleFlag();

    }

    public boolean reveal(int row, int column) {
        if (row < 0 || column < 0 || row >= board.length || column >= board[row].length) {
            throw new IndexOutOfBoundsException();
        }

        Cell cell = board[row][column];
        if (!cell.isFlagged()) {

            cell.reveal();
            if (cell instanceof CellMine) {
                return true;
            }

            revealAdjacents(row,column);
            
        }
        
        return false;
    }

    private void revealAdjacents(int row, int column) {

        // Coordenadas que nos quedan por explorar, creamos una cola y añadimos la primera
        CoordinateQueue toExplore = new CoordinateQueue(board.length*board[row].length);
        toExplore.enqueue(new Coordinate(row, column));

        // Mientras tengamos una coordenada pendiente
        while (toExplore.isNotEmpty()) {
            // La sacamos de la cola
          
            Coordinate coordinate = toExplore.dequeue();

            // Recorremos las 8 de alrededor
            for (int r = -1; r <=1; r++) {
                for (int c = -1; c <= 1; c++) {
                    int destinationRow = coordinate.getRow() + r;
                    int destinationColumn = coordinate.getColumn() + c;
                    
                    // Esta dentro del rango,
                    if (destinationRow >= 0
                        && destinationColumn >= 0
                        && destinationRow < board.length
                        && destinationColumn < board[destinationRow].length) {
                        

                        Cell cell = board[destinationRow][destinationColumn];
                        if (!cell.isRevealed()) {
                           if (cell instanceof CellSafe safe) {
                            
                                safe.reveal();
                                if (safe.getMines()==0) {
                                    toExplore.enqueue(new Coordinate(destinationRow, destinationColumn));
                                }
                            }
                        }
                    }
                }
            }

        }

    }
}
