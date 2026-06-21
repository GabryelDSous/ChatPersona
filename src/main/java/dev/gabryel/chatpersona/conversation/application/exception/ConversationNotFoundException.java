package dev.gabryel.chatpersona.conversation.application.exception;

public class ConversationNotFoundException extends RuntimeException {
    public ConversationNotFoundException() {
        super("Conversation not exists");
    }
}
