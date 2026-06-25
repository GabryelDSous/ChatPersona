package dev.gabryel.chatpersona.conversation.infrastructure.persistence.conversation;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaConversationRepository extends JpaRepository<ConversationEntity, UUID> {
    List<ConversationEntity> findByUserId(UUID userId);
}
