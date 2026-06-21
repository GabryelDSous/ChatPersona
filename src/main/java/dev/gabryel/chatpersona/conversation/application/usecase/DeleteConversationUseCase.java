package dev.gabryel.chatpersona.conversation.application.usecase;

import dev.gabryel.chatpersona.conversation.application.exception.ConversationNotFoundException;
import dev.gabryel.chatpersona.conversation.application.exception.UserNotConversationOwnerException;
import dev.gabryel.chatpersona.conversation.domain.Conversation;
import dev.gabryel.chatpersona.conversation.domain.ConversationRepository;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DeleteConversationUseCase {
    private final UserRepository userRepository;
    private final ConversationRepository conversationRepository;

    public DeleteConversationUseCase(UserRepository userRepository, ConversationRepository conversationRepository) {
        this.userRepository = userRepository;
        this.conversationRepository = conversationRepository;
    }

    public void execute(UUID authUserId, UUID conversationId) {
        userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);

        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(ConversationNotFoundException::new);

        if (!conversation.getUserId().equals(authUserId))
            throw new UserNotConversationOwnerException();

        conversationRepository.delete(conversation);
    }
}
