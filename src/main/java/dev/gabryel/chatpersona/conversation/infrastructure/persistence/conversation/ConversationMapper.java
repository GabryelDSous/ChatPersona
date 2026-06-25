package dev.gabryel.chatpersona.conversation.infrastructure.persistence.conversation;

import dev.gabryel.chatpersona.conversation.domain.Conversation;
import org.springframework.stereotype.Component;

@Component
public class ConversationMapper {

    public Conversation toDomain(ConversationEntity entity) {
        return new Conversation(
                entity.getId(),
                entity.getCharacterId(),
                entity.getUserId()
        );
    }

    public ConversationEntity toEntity(Conversation conversation) {
        return new ConversationEntity(
                conversation.getId(),
                conversation.getCharacterId(),
                conversation.getUserId()
        );
    }
}
