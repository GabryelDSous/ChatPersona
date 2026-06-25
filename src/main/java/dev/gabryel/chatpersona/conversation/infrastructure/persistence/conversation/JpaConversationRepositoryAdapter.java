package dev.gabryel.chatpersona.conversation.infrastructure.persistence.conversation;

import dev.gabryel.chatpersona.conversation.domain.Conversation;
import dev.gabryel.chatpersona.conversation.domain.ConversationRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaConversationRepositoryAdapter implements ConversationRepository {
    private final JpaConversationRepository conversationRepository;
    private final ConversationMapper conversationMapper;

    public JpaConversationRepositoryAdapter(JpaConversationRepository conversationRepository, ConversationMapper conversationMapper) {
        this.conversationRepository = conversationRepository;
        this.conversationMapper = conversationMapper;
    }

    @Override
    public Optional<Conversation> findById(UUID id) {
        return conversationRepository.findById(id)
                .map(conversationMapper::toDomain);
    }

    @Override
    public List<Conversation> findByUserId(UUID userId) {
        return conversationRepository.findByUserId(userId).stream()
                .map(conversationMapper::toDomain)
                .toList();
    }

    @Override
    public Conversation save(Conversation conversation) {
        ConversationEntity entity = conversationMapper.toEntity(conversation);
        ConversationEntity saved = conversationRepository.save(entity);
        return conversationMapper.toDomain(saved);
    }

    @Override
    public void delete(Conversation conversation) {
        conversationRepository.deleteById(conversation.getId());
    }
}
