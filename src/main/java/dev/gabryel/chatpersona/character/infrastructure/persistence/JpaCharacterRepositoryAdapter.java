package dev.gabryel.chatpersona.character.infrastructure.persistence;

import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaCharacterRepositoryAdapter implements CharacterRepository {
    private final JpaCharacterRepository jpaCharacterRepository;
    private final CharacterMapper characterMapper;

    public JpaCharacterRepositoryAdapter(JpaCharacterRepository jpaCharacterRepository, CharacterMapper characterMapper) {
        this.jpaCharacterRepository = jpaCharacterRepository;
        this.characterMapper = characterMapper;
    }

    @Override
    public Optional<Character> findById(UUID characterId) {
        return jpaCharacterRepository.findById(characterId)
                .map(characterMapper::toCharacter);
    }

    @Override
    public List<Character> findByCreatorId(UUID creatorId) {
        return jpaCharacterRepository.findByCreatorId(creatorId).stream()
                .map(characterMapper::toCharacter)
                .toList();
    }

    @Override
    public List<Character> findByNameContainingIgnoreCase(String name) {
        return jpaCharacterRepository.findByNameContainingIgnoreCase(name).stream()
                .map(characterMapper::toCharacter)
                .toList();
    }

    @Override
    public List<Character> findByIds(List<UUID> ids) {
        return jpaCharacterRepository.findByIdIn(ids).stream()
                .map(characterMapper::toCharacter)
                .toList();
    }

    @Override
    public List<Character> findAll() {
        return jpaCharacterRepository.findAll().stream()
                .map(characterMapper::toCharacter)
                .toList();
    }

    @Override
    public Character save(Character character) {
        CharacterEntity characterEntity = characterMapper.toEntity(character);
        CharacterEntity savedEntity = jpaCharacterRepository.save(characterEntity);

        return characterMapper.toCharacter(savedEntity);
    }

    @Override
    public void delete(Character character) {
        CharacterEntity delete = characterMapper.toEntity(character);
        jpaCharacterRepository.delete(delete);
    }
}
