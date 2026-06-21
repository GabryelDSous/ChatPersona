package dev.gabryel.chatpersona.conversation.application.exception;

public class UserNotConversationOwnerException extends RuntimeException {
    public UserNotConversationOwnerException() {
        super("User is not conversation owner");
    }
}
