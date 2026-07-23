package dev.gabryel.chatpersona.conversation.application.usecase;

import dev.gabryel.chatpersona.conversation.application.dto.UpdateMessageRequest;
import dev.gabryel.chatpersona.conversation.application.dto.UpdateMessageResponse;
import dev.gabryel.chatpersona.conversation.application.exception.ConversationNotFoundException;
import dev.gabryel.chatpersona.conversation.application.exception.MessageNotFoundException;
import dev.gabryel.chatpersona.conversation.application.exception.MessageNotFoundInConversationException;
import dev.gabryel.chatpersona.conversation.application.exception.UserNotConversationOwnerException;
import dev.gabryel.chatpersona.conversation.domain.Conversation;
import dev.gabryel.chatpersona.conversation.domain.ConversationRepository;
import dev.gabryel.chatpersona.conversation.domain.Message;
import dev.gabryel.chatpersona.conversation.domain.MessageRepository;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class UpdateMessageUseCase {
    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;

    public UpdateMessageUseCase(MessageRepository messageRepository, ConversationRepository conversationRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.conversationRepository = conversationRepository;
        this.userRepository = userRepository;
    }

    public UpdateMessageResponse execute(UUID authUserId, UUID conversationId, UUID messageId, UpdateMessageRequest request) {
        userRepository.findById(authUserId)
                .orElseThrow(AuthUserNotFoundException::new);
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(ConversationNotFoundException::new);

        if (!conversation.getUserId().equals(authUserId))
            throw new UserNotConversationOwnerException();

        Message message = messageRepository.findById(messageId)
                .orElseThrow(MessageNotFoundException::new);

        if (!conversation.getId().equals(message.getConversationId()))
            throw new MessageNotFoundInConversationException();

        message.changeContent(request.content());
        message.changeUpdateAt(Instant.now());

        Message saved = messageRepository.save(message);

        return new UpdateMessageResponse(saved.getContent(), saved.getUpdatedAt());
    }
}
