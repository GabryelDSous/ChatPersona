package dev.gabryel.chatpersona.conversation.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MessageRepository {
    Optional<Message> findById(UUID id);
    List<Message> findByConversationId(UUID conversationId);

    Message save(Message message);

    List<Message> saveAll(List<Message> messages);

    void delete(Message message);
}
