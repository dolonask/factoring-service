package kg.dev.exceptions.handler;

import io.jsonwebtoken.ExpiredJwtException;
import kg.dev.exceptions.AuthException;
import kg.dev.exceptions.EmployeeException;
import kg.dev.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Component
public class ControllerAdvice {
    @org.springframework.web.bind.annotation.ExceptionHandler(AuthException.class)
    public ResponseEntity<?> handleOtpExpiredException(AuthException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getCode(), ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(EmployeeException.class)
    public ResponseEntity<?> handleEmployeeException(EmployeeException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getCode(), ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.valueOf(ex.getCode()));
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<?> expiredJwtException(ExpiredJwtException ex) {
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), "Истекло время токена");
        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }
}
