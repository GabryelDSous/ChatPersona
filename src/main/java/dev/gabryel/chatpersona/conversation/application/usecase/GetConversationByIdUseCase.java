package dev.gabryel.chatpersona.conversation.application.usecase;

import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.character.exception.CharacterNotFoundException;
import dev.gabryel.chatpersona.conversation.application.dto.GetConversationByIdResponse;
import dev.gabryel.chatpersona.conversation.application.exception.ConversationNotFoundException;
import dev.gabryel.chatpersona.conversation.application.exception.UserNotConversationOwnerException;
import dev.gabryel.chatpersona.conversation.domain.Conversation;
import dev.gabryel.chatpersona.conversation.domain.ConversationRepository;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class GetConversationByIdUseCase {
    private final UserRepository userRepository;
    private final CharacterRepository characterRepository;
    private final ConversationRepository conversationRepository;

    public GetConversationByIdUseCase(UserRepository userRepository, CharacterRepository characterRepository, ConversationRepository conversationRepository) {
        this.userRepository = userRepository;
        this.characterRepository = characterRepository;
        this.conversationRepository = conversationRepository;
    }

    public GetConversationByIdResponse execute(UUID authUserId, UUID conversationId) {
        userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);

        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(ConversationNotFoundException::new);

        if (!conversation.getUserId().equals(authUserId))
            throw new UserNotConversationOwnerException();

        Character character = characterRepository.findById(conversation.getCharacterId())
                .orElseThrow(CharacterNotFoundException::new);

        return new GetConversationByIdResponse(
            conversation.getId(), character.getName(), conversation.getMessages()
        );
    }
}
