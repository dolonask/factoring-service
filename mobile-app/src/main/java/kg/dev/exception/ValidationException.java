package kg.dev.exception;

public class ValidationException extends BaseException{
    public ValidationException(int code, String message) {
        super(code, message);
    }
}
