package dev.gabryel.chatpersona.conversation.infrastructure.persistence.message;

import dev.gabryel.chatpersona.conversation.domain.Message;
import dev.gabryel.chatpersona.conversation.domain.MessageRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class JpaMessageRepositoryAdapter implements MessageRepository {
    private final JpaMessageRepository messageRepository;
    private final MessageMapper messageMapper;

    public JpaMessageRepositoryAdapter(JpaMessageRepository messageRepository, MessageMapper messageMapper) {
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
    }

    @Override
    public List<Message> findByConversationId(UUID conversationId) {
        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId).stream()
                .map(messageMapper::toDomain)
                .toList();
    }

    @Override
    public Message save(Message message) {
        MessageEntity entity = messageMapper.toEntity(message);
        MessageEntity saved = messageRepository.save(entity);
        return messageMapper.toDomain(saved);
    }

    @Override
    public List<Message> saveAll(List<Message> messages) {
        List<MessageEntity> entities = messages.stream()
                .map(messageMapper::toEntity).toList();
        List<MessageEntity> messagesSaved = messageRepository.saveAll(entities);
        return messagesSaved.stream()
                .map(messageMapper::toDomain)
                .toList();
    }
}
