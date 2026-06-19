package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.GetCharacterResponse;
import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.character.exception.CharacterNotFoundException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class GetCharacterByIdUseCase {
    private final CharacterRepository characterRepository;

    public GetCharacterByIdUseCase(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public GetCharacterResponse execute(UUID id) {
        Character character = characterRepository.findById(id)
                .orElseThrow(CharacterNotFoundException::new);
        return new GetCharacterResponse(
                character.getName(), character.getTagline(), character.getDescription(), character.getGreeting()
        );
    }
}
