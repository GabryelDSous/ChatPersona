package dev.gabryel.chatpersona.character.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CharacterRepository {
    Optional<Character> findById(UUID characterId);
    List<Character> findByCreatorId(UUID creatorId);
    List<Character> findByNameContainingIgnoreCase(String name);
    List<Character> findByIds(List<UUID> ids);
    List<Character> findAll();

    Character save(Character character);

    void delete(Character character);
}
