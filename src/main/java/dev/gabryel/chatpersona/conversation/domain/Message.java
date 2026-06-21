package dev.gabryel.chatpersona.conversation.domain;

public class Message {
    private MessageRole role;
    private String content;

    public Message(MessageRole role, String content) {
        if (role == null)
            throw new IllegalArgumentException("Role cannot be null");
        if (content == null || content.isBlank())
            throw new IllegalArgumentException("Content cannot be blank");

        this.role = role;
        this.content = content;
    }

    public MessageRole getRole() {
        return role;
    }

    public String getContent() {
        return content;
    }
}
