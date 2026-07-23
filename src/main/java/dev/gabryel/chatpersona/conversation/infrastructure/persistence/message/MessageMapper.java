package dev.gabryel.chatpersona.conversation.infrastructure.persistence.message;

import dev.gabryel.chatpersona.conversation.domain.Message;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper {

    public Message toDomain(MessageEntity entity) {
        return new Message(
                entity.getId(),
                entity.getConversationId(),
                entity.getRole(),
                entity.getContent(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public MessageEntity toEntity(Message message) {
        return new MessageEntity(
                message.getId(),
                message.getConversationId(),
                message.getRole(),
                message.getContent(),
                message.getCreatedAt(),
                message.getUpdatedAt()
        );
    }
}
