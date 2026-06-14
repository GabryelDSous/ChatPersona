package dev.gabryel.chatpersona.user.application.exception;

public class EmailAlreadyExists extends RuntimeException {
    public EmailAlreadyExists() {
        super("Email already exists");
    }
}
