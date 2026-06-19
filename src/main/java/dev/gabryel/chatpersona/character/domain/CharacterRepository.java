package dev.gabryel.chatpersona.character.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CharacterRepository {
    Optional<Character> findById(UUID id);
    List<Character> findByCreatorId(UUID id);
    List<Character> findByNameContainingIgnoreCase(String name);

    Character save(Character character);

    void delete(Character character);
}
