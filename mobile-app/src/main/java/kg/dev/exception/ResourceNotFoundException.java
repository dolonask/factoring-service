package kg.dev.exception;

import java.util.function.Supplier;

public class ResourceNotFoundException extends BaseException {
    public ResourceNotFoundException(int code, String message) {
        super(code, message);
    }
}
