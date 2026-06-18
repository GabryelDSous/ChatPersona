package dev.gabryel.chatpersona.chat.application.usecase;

import dev.gabryel.chatpersona.chat.application.dto.CreateCharacterRequest;
import dev.gabryel.chatpersona.chat.application.dto.CreateCharacterResponse;
import dev.gabryel.chatpersona.chat.domain.Character;
import dev.gabryel.chatpersona.chat.domain.CharacterRepository;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CreateCharacterUseCase {
    private final CharacterRepository characterRepository;
    private final UserRepository userRepository;

    public CreateCharacterUseCase(CharacterRepository characterRepository, UserRepository userRepository) {
        this.characterRepository = characterRepository;
        this.userRepository = userRepository;
    }

    public CreateCharacterResponse execute(UUID creatorId, CreateCharacterRequest request) {
        User user = userRepository.findById(creatorId)
                .orElseThrow(AuthUserNotFoundException::new);
        Character character = new Character(
                UUID.randomUUID(),
                user.getId(),
                request.name(),
                request.tagline(),
                request.description(),
                request.greeting()
        );

        Character characterSaved = characterRepository.save(character);
        return new CreateCharacterResponse(characterSaved.getId(), characterSaved.getName());
    }
}
