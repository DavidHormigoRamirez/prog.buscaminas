public class CellSafe extends Cell {



    private int mines;

    public CellSafe(int mines) {
        super();
        this.mines = mines;
    }

    public CellSafe() {
        this(0);
    }

    public void add() {
        this.mines++;
    }

    public int getMines() {
        return mines;
    }

    @Override
    public String toString() {
        if (super.isRevealed()) {
            if (mines >= 1) {
                return Cell.COLORS[this.mines-1] + " " + this.mines + " " + Cell.RESET;
            }
            else {
                return Cell.REVEALED;
            }
        }
        else{
            return super.toString();
        }
    }
}
