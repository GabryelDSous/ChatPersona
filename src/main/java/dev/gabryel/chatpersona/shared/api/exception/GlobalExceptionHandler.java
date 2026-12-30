package dev.gabryel.chatpersona.shared.api.exception;

import dev.gabryel.chatpersona.character.exception.*;
import dev.gabryel.chatpersona.conversation.application.exception.ConversationNotFoundException;
import dev.gabryel.chatpersona.conversation.application.exception.MessageNotFoundException;
import dev.gabryel.chatpersona.conversation.application.exception.MessageNotFoundInConversationException;
import dev.gabryel.chatpersona.conversation.application.exception.UserNotConversationOwnerException;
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

    @ExceptionHandler(InvalidImageException.class)
    public ResponseEntity<ErrorMessage> handleInvalidImageException(InvalidImageException ex,
                                                                            HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(UnsupportedImageTypeException.class)
    public ResponseEntity<ErrorMessage> handleUnsupportedImageTypeException(UnsupportedImageTypeException ex,
                                                                      HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.UNSUPPORTED_MEDIA_TYPE.value(),
                HttpStatus.UNSUPPORTED_MEDIA_TYPE.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).body(error);
    }

    @ExceptionHandler(ImageTooLargeException.class)
    public ResponseEntity<ErrorMessage> handleImageTooLargerException(ImageTooLargeException ex,
                                                                      HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.PAYLOAD_TOO_LARGE.value(),
                HttpStatus.PAYLOAD_TOO_LARGE.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).body(error);
    }

    @ExceptionHandler(MessageNotFoundInConversationException.class)
    public ResponseEntity<ErrorMessage> handleMessageNotFoundInConversationException(MessageNotFoundInConversationException ex,
                                                                       HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "NOT FOUND",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(MessageNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleMessageNotFoundException(MessageNotFoundException ex,
                                                   HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "NOT FOUND",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(UserNotConversationOwnerException.class)
    public ResponseEntity<ErrorMessage> handleUserNotConversationOwnerException(UserNotConversationOwnerException ex,
                                                                            HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.FORBIDDEN.value(),
                "FORBIDDEN",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
    }

    @ExceptionHandler(ConversationNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleConversationNotFoundException(ConversationNotFoundException ex,
                                                                             HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "NOT FOUND",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(UserNotCharacterOwnerException.class)
    public ResponseEntity<ErrorMessage> handleUserNotCharacterOwnerException(UserNotCharacterOwnerException ex,
                                                                         HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.FORBIDDEN.value(),
                "FORBIDDEN",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
    }

    @ExceptionHandler(CharacterNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleCharacterNotFoundException(CharacterNotFoundException ex,
                                                                         HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "NOT FOUND",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(AuthUserNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleAuthUserNotFoundException(AuthUserNotFoundException ex,
                                                                        HttpServletRequest request) {
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "NOT FOUND",
                ex.getMessage(),
                request.getRequestURI()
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
                request.getRequestURI()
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
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }
}