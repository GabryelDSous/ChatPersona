package dev.gabryel.chatpersona.conversation.application.exception;

public class MessageNotFoundInConversationException extends RuntimeException {
    public MessageNotFoundInConversationException() {
        super("Conversation is not message owner");
    }
}
