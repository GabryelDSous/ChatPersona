package dev.gabryel.chatpersona.character.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaCharacterRepository extends JpaRepository<CharacterEntity, UUID> {
    List<CharacterEntity> findByCreatorId(UUID id);
    List<CharacterEntity> findByNameContainingIgnoreCase(String name);
}
