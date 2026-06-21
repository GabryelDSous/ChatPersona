package dev.gabryel.chatpersona.conversation.application.usecase;

import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.character.exception.CharacterNotFoundException;
import dev.gabryel.chatpersona.conversation.application.dto.StartConversationRequest;
import dev.gabryel.chatpersona.conversation.application.dto.StartConversationResponse;
import dev.gabryel.chatpersona.conversation.domain.Conversation;
import dev.gabryel.chatpersona.conversation.domain.ConversationRepository;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class StartConversationUseCase {
    private final UserRepository userRepository;
    private final CharacterRepository characterRepository;
    private final ConversationRepository conversationRepository;

    public StartConversationUseCase(UserRepository userRepository, CharacterRepository characterRepository, ConversationRepository conversationRepository) {
        this.userRepository = userRepository;
        this.characterRepository = characterRepository;
        this.conversationRepository = conversationRepository;
    }

    public StartConversationResponse execute(UUID authUserId, StartConversationRequest request) {
        userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);
        characterRepository.findById(request.characterId()).orElseThrow(CharacterNotFoundException::new);

        Conversation conversation = new Conversation(
                UUID.randomUUID(),
                request.characterId(),
                authUserId
        );

        Conversation conversationSaved = conversationRepository.save(conversation);

        return new StartConversationResponse(
                conversationSaved.getId()
        );
    }
}
