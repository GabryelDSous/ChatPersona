package dev.gabryel.chatpersona.conversation.application.usecase;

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

import java.util.UUID;

@Component
public class DeleteMessageUseCase {
    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;

    public DeleteMessageUseCase(MessageRepository messageRepository, ConversationRepository conversationRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.conversationRepository = conversationRepository;
        this.userRepository = userRepository;
    }

    public void execute(UUID authUserId, UUID conversationId, UUID messageId) {
        userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);

        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(ConversationNotFoundException::new);

        if (!conversation.getUserId().equals(authUserId))
            throw new UserNotConversationOwnerException();

        Message message = messageRepository.findById(messageId)
                .orElseThrow(MessageNotFoundException::new);

        if (!conversation.getId().equals(message.getConversationId()))
            throw new MessageNotFoundInConversationException();

        messageRepository.delete(message);
    }
}
