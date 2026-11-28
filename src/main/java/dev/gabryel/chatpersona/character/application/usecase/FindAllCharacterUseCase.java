package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.FindAllCharacterResponse;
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
public class FindAllCharacterUseCase {
    private final CharacterRepository characterRepository;
    private final UserRepository userRepository;


    public FindAllCharacterUseCase(CharacterRepository characterRepository, UserRepository userRepository) {
        this.characterRepository = characterRepository;
        this.userRepository = userRepository;
    }

    public List<FindAllCharacterResponse> execute() {
        List<Character> characters = characterRepository.findAll();
        List<UUID> creatorsId = characters.stream()
                .map(Character::getCreatorId)
                .distinct()
                .toList();

        List<User> users = userRepository.findUsersByIds(creatorsId);
        Map<UUID, String> usersById = users.stream()
                .collect(Collectors.toMap(
                        User::getId,
                        User::getEmail
                ));
        return characters.stream()
                .map(character -> new FindAllCharacterResponse(
                        character.getId(),
                        character.getName(),
                        character.getTagline(),
                        usersById.get(character.getCreatorId())
                ))
                .toList();
    }
}
