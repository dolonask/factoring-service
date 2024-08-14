package kg.dev.exceptions;

public class AuthException extends BaseException {
    public AuthException(int code, String message) {
        super(code, message);
    }
}
