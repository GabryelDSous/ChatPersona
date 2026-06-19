package dev.gabryel.chatpersona.character.application.usecase;

import dev.gabryel.chatpersona.character.application.dto.UpdateCharacterRequest;
import dev.gabryel.chatpersona.character.application.dto.UpdateCharacterResponse;
import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.character.exception.CharacterNotFoundException;
import dev.gabryel.chatpersona.character.exception.UserNotCharacterOwnerException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UpdateCharacterUseCase {
    private final CharacterRepository characterRepository;

    public UpdateCharacterUseCase(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public UpdateCharacterResponse execute(UUID authUserId, UUID characterId, UpdateCharacterRequest request) {
        Character character = characterRepository.findById(characterId)
                .orElseThrow(CharacterNotFoundException::new);

        if (!character.getCreatorId().equals(authUserId))
            throw new UserNotCharacterOwnerException();

        character.changeName(request.name());
        character.changeTagline(request.tagline());
        character.changeDescription(request.description());
        character.changeGreeting(request.greeting());

        Character characterSaved = characterRepository.save(character);

        return new UpdateCharacterResponse(
                characterSaved.getId() ,characterSaved.getName(), characterSaved.getTagline()
        );
    }
}
