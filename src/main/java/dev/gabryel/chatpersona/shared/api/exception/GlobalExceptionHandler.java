package dev.gabryel.chatpersona.shared.api.exception;

import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.application.exception.EmailAlreadyExistsException;
import dev.gabryel.chatpersona.user.application.exception.InvalidCredentialsException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthUserNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleAuthUserNotFoundException(AuthUserNotFoundException ex,
                                                                        HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "NOT FOUND",
                ex.getMessage(),
                request.getPathInfo()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorMessage> handleEmailNotFoundException(InvalidCredentialsException ex,
                                                                     HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.UNAUTHORIZED.value(),
                "UNAUTHORIZED",
                ex.getMessage(),
                request.getPathInfo()
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorMessage> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex,
                                                                          HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                "CONFLICT",
                ex.getMessage(),
                request.getPathInfo()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }
}