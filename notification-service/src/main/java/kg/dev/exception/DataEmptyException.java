package kg.dev.exception;

public class DataEmptyException extends RuntimeException{
    public DataEmptyException() {}
    public DataEmptyException(String message) {
        super(message);
    }
}
