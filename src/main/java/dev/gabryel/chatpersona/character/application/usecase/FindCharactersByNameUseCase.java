package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.SearchCharacterResponse;
import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FindCharactersByNameUseCase {
    private final CharacterRepository characterRepository;

    public FindCharactersByNameUseCase(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public List<SearchCharacterResponse> execute(String name) {
        List<Character> characters = characterRepository.findByNameContainingIgnoreCase(name);
        return characters.stream()
                .map(c -> new SearchCharacterResponse(
                        c.getId(), c.getName(), c.getTagline(), c.getDescription()
                )
                ).toList();
    }
}
