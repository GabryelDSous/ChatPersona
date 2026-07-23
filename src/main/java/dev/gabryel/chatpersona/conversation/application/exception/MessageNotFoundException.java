package dev.gabryel.chatpersona.conversation.application.exception;

public class MessageNotFoundException extends RuntimeException {
    public MessageNotFoundException() {
        super("Message not found");
    }
}
