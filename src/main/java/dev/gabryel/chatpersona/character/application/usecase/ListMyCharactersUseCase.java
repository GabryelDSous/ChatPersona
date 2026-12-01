package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.SearchCharacterResponse;
import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class ListMyCharactersUseCase {
    private final CharacterRepository characterRepository;
    private final UserRepository userRepository;

    public ListMyCharactersUseCase(CharacterRepository characterRepository, UserRepository userRepository) {
        this.characterRepository = characterRepository;
        this.userRepository = userRepository;
    }

    public List<SearchCharacterResponse> execute(UUID authUserId) {
        userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);

        List<Character> characters = characterRepository.findByCreatorId(authUserId);
        List<UUID> usersId = characters.stream()
                .map(Character::getCreatorId)
                .distinct()
                .toList();

        Map<UUID, String> usersById = userRepository.findUsersByIds(usersId).stream()
                .collect(Collectors.toMap(
                        User::getId,
                        User::getEmail
                ));

        return characters.stream()
                .map(c -> new SearchCharacterResponse(
                        c.getId(), c.getName(), c.getTagline(), usersById.get(c.getCreatorId())
                ))
                .toList();
    }
}
