package dev.gabryel.chatpersona.conversation.domain;

import java.time.Instant;
import java.util.UUID;

public class Message {
    private UUID id;
    private UUID conversationId;
    private MessageRole role;
    private String content;
    private Instant createdAt;
    private Instant updatedAt;

    public Message(UUID id, UUID conversationId, MessageRole role, String content, Instant createdAt, Instant updatedAt) {
        if (id == null)
            throw new IllegalArgumentException("Id cannot be null");
        if (conversationId == null)
            throw new IllegalArgumentException("Conversation id cannot be null");
        if (role == null)
            throw new IllegalArgumentException("Role cannot be null");
        if (createdAt == null)
            throw new IllegalArgumentException("CreatedAt cannot be blank");

        this.id = id;
        this.conversationId = conversationId;
        this.role = role;
        changeContent(content);
        this.createdAt = createdAt;
        changeUpdateAt(updatedAt);
    }

    public void changeContent(String newContent) {
        if (newContent == null || newContent.isBlank())
            throw new IllegalArgumentException("Message cannot be blank");
        this.content = newContent.trim();
    }

    public void changeUpdateAt(Instant newUpdatedAt) {
        if (newUpdatedAt == null)
            throw new IllegalArgumentException("UpdatedAt cannot be blank");
        this.updatedAt = newUpdatedAt;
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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
