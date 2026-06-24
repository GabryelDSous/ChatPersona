package dev.gabryel.chatpersona.conversation.domain;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    List<Message> findByConversationId(UUID conversationId);

    Message save(Message message);

    List<Message> saveAll(List<Message> messages);
}
