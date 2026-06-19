package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.SearchCharacterResponse;
import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class ListMyCharactersUseCase {
    private final CharacterRepository characterRepository;

    public ListMyCharactersUseCase(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public List<SearchCharacterResponse> execute(UUID authUserId) {
        List<Character> characters = characterRepository.findByCreatorId(authUserId);

        return characters.stream()
                .map(c -> new SearchCharacterResponse(
                        c.getId(), c.getName(), c.getTagline(), c.getDescription()
                ))
                .toList();
    }
}
