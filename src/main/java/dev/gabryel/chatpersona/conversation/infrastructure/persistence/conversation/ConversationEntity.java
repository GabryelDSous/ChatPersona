package dev.gabryel.chatpersona.conversation.infrastructure.persistence.conversation;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "tb_conversations")
public class ConversationEntity {
    @Id
    private UUID id;

    @Column(name = "character_id", nullable = false)
    private UUID characterId;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    public ConversationEntity() {
    }

    public ConversationEntity(UUID id, UUID characterId, UUID userId) {
        this.id = id;
        this.characterId = characterId;
        this.userId = userId;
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
}
