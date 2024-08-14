package kg.dev.exception;

public class UnexpectedActionException extends BaseException{
    public UnexpectedActionException(int code, String message) {
        super(code, message);
    }
}