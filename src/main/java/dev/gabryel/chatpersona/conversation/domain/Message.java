package dev.gabryel.chatpersona.conversation.domain;

import java.util.UUID;

public class Message {
    private UUID id;
    private UUID conversationId;
    private MessageRole role;
    private String content;

    public Message(UUID id, UUID conversationId, MessageRole role, String content) {
        if (id == null)
            throw new IllegalArgumentException("Id cannot be null");
        if (conversationId == null)
            throw new IllegalArgumentException("Conversation id cannot be null");
        if (role == null)
            throw new IllegalArgumentException("Role cannot be null");
        if (content == null || content.isBlank())
            throw new IllegalArgumentException("Content cannot be blank");

        this.id = id;
        this.conversationId = conversationId;
        this.role = role;
        this.content = content.trim();
    }

    public UUID getId() {
        return id;
    }

    public UUID getConversationId() {
        return conversationId;
    }

    public MessageRole getRole() {
        return role;
    }

    public String getContent() {
        return content;
    }
}
