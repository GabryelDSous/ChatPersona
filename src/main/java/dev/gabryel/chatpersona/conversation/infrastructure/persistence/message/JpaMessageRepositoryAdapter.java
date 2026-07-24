package dev.gabryel.chatpersona.conversation.infrastructure.persistence.message;

import dev.gabryel.chatpersona.conversation.domain.Message;
import dev.gabryel.chatpersona.conversation.domain.MessageRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaMessageRepositoryAdapter implements MessageRepository {
    private final JpaMessageRepository jpaMessageRepository;
    private final MessageMapper messageMapper;

    public JpaMessageRepositoryAdapter(JpaMessageRepository jpaMessageRepository, MessageMapper messageMapper) {
        this.jpaMessageRepository = jpaMessageRepository;
        this.messageMapper = messageMapper;
    }

    @Override
    public Optional<Message> findById(UUID id) {
        return jpaMessageRepository.findById(id).map(messageMapper::toDomain);
    }

    @Override
    public List<Message> findByConversationId(UUID conversationId) {
        return jpaMessageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId).stream()
                .map(messageMapper::toDomain)
                .toList();
    }

    @Override
    public Message save(Message message) {
        MessageEntity entity = messageMapper.toEntity(message);
        MessageEntity saved = jpaMessageRepository.save(entity);
        return messageMapper.toDomain(saved);
    }

    @Override
    public List<Message> saveAll(List<Message> messages) {
        List<MessageEntity> entities = messages.stream()
                .map(messageMapper::toEntity).toList();
        List<MessageEntity> messagesSaved = jpaMessageRepository.saveAll(entities);
        return messagesSaved.stream()
                .map(messageMapper::toDomain)
                .toList();
    }

    @Override
    public void delete(Message message) {
        jpaMessageRepository.deleteById(message.getId());
    }
}
