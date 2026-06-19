package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.character.exception.CharacterNotFoundException;
import dev.gabryel.chatpersona.character.exception.UserNotCharacterOwnerException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DeleteCharacterUseCase {
    private final CharacterRepository characterRepository;

    public DeleteCharacterUseCase(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public void execute(UUID authUserId,  UUID characterId) {
        Character character = characterRepository.findById(characterId)
                .orElseThrow(CharacterNotFoundException::new);

        if (!character.getCreatorId().equals(authUserId))
            throw new UserNotCharacterOwnerException();
        characterRepository.delete(character);
    }
}
