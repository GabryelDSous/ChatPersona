package dev.gabryel.chatpersona.character.exception;

public class UserNotCharacterOwnerException extends RuntimeException {
    public UserNotCharacterOwnerException() {
        super("User is not owner this character");
    }
}
