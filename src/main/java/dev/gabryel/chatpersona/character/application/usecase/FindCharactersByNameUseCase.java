package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.FindCharactersByNameResponse;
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

    public List<FindCharactersByNameResponse> execute(String name) {
        List<Character> characters = characterRepository.findByName(name);
        return characters.stream()
                .map(c -> new FindCharactersByNameResponse(
                        c.getName(), c.getTagline()
                )
                ).toList();
    }
}
