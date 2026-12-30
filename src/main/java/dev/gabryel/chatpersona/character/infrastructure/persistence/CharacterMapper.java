package dev.gabryel.chatpersona.character.infrastructure.persistence;

import dev.gabryel.chatpersona.character.domain.Character;
import org.springframework.stereotype.Component;

@Component
public class CharacterMapper {

    public Character toCharacter(CharacterEntity entity) {
        return new Character(
                entity.getId(),
                entity.getCreatorId(),
                entity.getName(),
                entity.getTagline(),
                entity.getDescription(),
                entity.getGreeting(),
                entity.getImageKey()
        );
    }

    public CharacterEntity toEntity(Character character) {
        return new CharacterEntity(
                character.getId(),
                character.getCreatorId(),
                character.getName(),
                character.getTagline(),
                character.getDescription(),
                character.getGreeting(),
                character.getImageKey()
        );
    }
}
