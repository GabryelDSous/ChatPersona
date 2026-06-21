package dev.gabryel.chatpersona.conversation.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ConversationRepository {
    Optional<Conversation> findById(UUID id);
    List<Conversation> findByUserId(UUID userId);

    Conversation save(Conversation conversation);

    void delete(Conversation conversation);
}
