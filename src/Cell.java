public class Cell {

    public static final String RESET = "\033[0m";
    public static final String[] COLORS = {
            "\033[1;38;5;21;48;5;250m", // AZUL
            "\033[1;38;5;28;48;5;250m", // VERDE
            "\033[1;38;5;196;48;5;250m", // ROJO
            "\033[1;38;5;18;48;5;250m", // AZUL OSCURO
            "\033[1;38;5;88;48;5;250m",
            "\033[1;38;5;30;48;5;250m",
            "\033[1;38;5;16;48;5;250m",
            "\033[1;38;5;242;48;5;250m"
    };
    public static final String REVEALED = "\033[48;5;250m   \033[0m";

    private boolean revealed;
    private boolean flagged;

    @Override
    public String toString() {
        if (!revealed) {
            if (flagged)
                return "\033[48;5;250m F \033[0m";
            else {
                return REVEALED;
            }
        }
        return REVEALED;
    }

    public void reveal() {
        if (!flagged && !revealed)
            this.revealed = true;
    }

    public void toggleFlag() {
        this.flagged = !this.flagged;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public boolean isRevealed() {
        return revealed;
    }

}
