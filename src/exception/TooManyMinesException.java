package exception;

public class TooManyMinesException extends RuntimeException {
    public TooManyMinesException() {
        super("Too many mines, clown");
    }
}
