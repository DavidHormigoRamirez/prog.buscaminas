public class CellMine extends Cell {

    @Override
    public String toString() {
        if (super.isRevealed()) {
            return "\033[48;5;250m X \033[0m";
        }
        else{
            return super.toString();
        }
    }
}
