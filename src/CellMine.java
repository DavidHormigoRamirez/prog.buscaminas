public class CellMine extends Cell {

    @Override
    public String toString() {
        if (super.isRevealed()) {
            return "X";
        }
        else{
            return super.toString();
        }
    }
}
