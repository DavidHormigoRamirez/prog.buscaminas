public class CellSafe extends Cell {



    private int mines;

    public CellSafe(int mines) {
        super();
        this.mines = mines;
    }

    @Override
    public String toString() {
        if (super.isRevealed()) {
            return Cell.COLORS[this.mines-1] + this.mines + Cell.RESET;
        }
        else{
            return super.toString();
        }
    }

    public void add() {
        this.mines++;
    }
}
