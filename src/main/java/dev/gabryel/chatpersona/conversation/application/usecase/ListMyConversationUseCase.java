package dev.gabryel.chatpersona.conversation.application.usecase;

import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.conversation.application.dto.ListMyConversationResponse;
import dev.gabryel.chatpersona.conversation.domain.Conversation;
import dev.gabryel.chatpersona.conversation.domain.ConversationRepository;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class ListMyConversationUseCase {
    private final UserRepository userRepository;
    private final ConversationRepository conversationRepository;
    private final CharacterRepository characterRepository;

    public ListMyConversationUseCase(UserRepository userRepository, ConversationRepository conversationRepository, CharacterRepository characterRepository) {
        this.userRepository = userRepository;
        this.conversationRepository = conversationRepository;
        this.characterRepository = characterRepository;
    }

    public List<ListMyConversationResponse> execute(UUID authUserId) {
        userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);

        List<Conversation> conversations = conversationRepository.findByUserId(authUserId);

        List<UUID> characterIds = conversations.stream()
                .map(Conversation::getCharacterId)
                .distinct()
                .toList();

        Map<UUID, Character> characterMap = characterRepository.findByIds(characterIds).stream()
                .collect(Collectors.toMap(
                        Character::getId, Function.identity()
                ));

        return conversations.stream().map(c ->
                new ListMyConversationResponse(c.getId(), characterMap.get(c.getCharacterId()).getName())
        ).toList();
    }
}
