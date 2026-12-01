package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.SearchCharacterResponse;
import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class FindCharactersByNameUseCase {
    private final CharacterRepository characterRepository;
    private final UserRepository userRepository;

    public FindCharactersByNameUseCase(CharacterRepository characterRepository, UserRepository userRepository) {
        this.characterRepository = characterRepository;
        this.userRepository = userRepository;
    }

    public List<SearchCharacterResponse> execute(String name) {
        List<Character> characters = characterRepository.findByNameContainingIgnoreCase(name);
        List<UUID> usersId = characters.stream()
                .map(Character::getCreatorId)
                .distinct()
                .toList();

        List<User> users = userRepository.findUsersByIds(usersId);
        Map<UUID, String> usersById = users.stream()
                .collect(Collectors.toMap(
                        User::getId,
                        User::getEmail
                ));

        return characters.stream()
                .map(c -> new SearchCharacterResponse(
                        c.getId(), c.getName(), c.getTagline(), usersById.get(c.getCreatorId())
                )
                ).toList();
    }
}
