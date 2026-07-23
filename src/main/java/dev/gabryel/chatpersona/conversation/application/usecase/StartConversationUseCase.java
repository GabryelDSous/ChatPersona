package dev.gabryel.chatpersona.conversation.application.usecase;

import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.character.exception.CharacterNotFoundException;
import dev.gabryel.chatpersona.conversation.application.dto.StartConversationRequest;
import dev.gabryel.chatpersona.conversation.application.dto.StartConversationResponse;
import dev.gabryel.chatpersona.conversation.domain.*;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class StartConversationUseCase {
    private final UserRepository userRepository;
    private final CharacterRepository characterRepository;
    private final ConversationRepository conversationRepository;
    private final MessageRepository messageRepository;

    public StartConversationUseCase(UserRepository userRepository, CharacterRepository characterRepository, ConversationRepository conversationRepository, MessageRepository messageRepository) {
        this.userRepository = userRepository;
        this.characterRepository = characterRepository;
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
    }

    public StartConversationResponse execute(UUID authUserId, StartConversationRequest request) {
        userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);
        Character character = characterRepository.findById(request.characterId())
                .orElseThrow(CharacterNotFoundException::new);

        Conversation conversation = new Conversation(
                UUID.randomUUID(),
                request.characterId(),
                authUserId
        );

        Conversation conversationSaved = conversationRepository.save(conversation);



        Message greetingMessage = new Message(
                UUID.randomUUID(),
                conversation.getId(),
                MessageRole.ASSISTANT,
                character.getGreeting(),
                Instant.now(),
                Instant.now()
        );

        messageRepository.save(greetingMessage);

        return new StartConversationResponse(
                conversationSaved.getId()
        );
    }
}
