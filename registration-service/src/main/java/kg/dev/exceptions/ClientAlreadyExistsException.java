package kg.dev.exceptions;

public class ClientAlreadyExistsException extends BaseException {
    public ClientAlreadyExistsException(int code, String message) {
        super(code, message);
    }
}
