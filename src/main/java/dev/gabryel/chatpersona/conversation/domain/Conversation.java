package dev.gabryel.chatpersona.conversation.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Conversation {
    private UUID id;
    private UUID characterId;
    private UUID userId;
    private List<Message> messages;

    public Conversation(UUID id, UUID characterId, UUID userId) {
        this.id = id;
        this.characterId = characterId;
        this.userId = userId;
        messages = new ArrayList<>();
    }

    public void addMessage(Message message) {
        if (message == null) {
            throw new IllegalArgumentException();
        }
        messages.add(message);
    }

    public UUID getId() {
        return id;
    }

    public UUID getCharacterId() {
        return characterId;
    }

    public UUID getUserId() {
        return userId;
    }

    public List<Message> getMessages() {
        return List.copyOf(messages);
    }
}
