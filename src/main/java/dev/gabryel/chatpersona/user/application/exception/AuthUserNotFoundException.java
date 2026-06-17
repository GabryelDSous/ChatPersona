package dev.gabryel.chatpersona.user.application.exception;

public class AuthUserNotFoundException extends RuntimeException {
    public AuthUserNotFoundException() {
        super("Authenticated User not found");
    }
}
