package kg.dev.exceptions;

public class EntityNotFoundException extends BaseException {
    public EntityNotFoundException(int code, String message) {
        super(code, message);
    }
}
