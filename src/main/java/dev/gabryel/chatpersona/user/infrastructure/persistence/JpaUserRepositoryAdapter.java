package dev.gabryel.chatpersona.user.infrastructure.persistence;

import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import dev.gabryel.chatpersona.user.domain.UserRole;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaUserRepositoryAdapter implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public JpaUserRepositoryAdapter(JpaUserRepository userRepository) {
        this.jpaUserRepository = userRepository;
    }


    @Override
    public Optional<User> findById(UUID id) {
       return jpaUserRepository.findById(id)
               .map(UserPersistenceMapper::toUserDomain);
    }

    @Override
    public List<User> findByName(String name) {
        return jpaUserRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(UserPersistenceMapper::toUserDomain)
                .toList();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email)
                .map(UserPersistenceMapper::toUserDomain);
    }

    @Override
    public List<User> findByRole(UserRole role) {
        return jpaUserRepository.findByRole(role)
                .stream()
                .map(UserPersistenceMapper::toUserDomain)
                .toList();
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = UserPersistenceMapper.toUserEntity(user);
        UserEntity userSaved = jpaUserRepository.save(userEntity);
        return UserPersistenceMapper.toUserDomain(userSaved);
    }

    @Override
    public void delete(User user) {
        UserEntity userEntity = UserPersistenceMapper.toUserEntity(user);
        jpaUserRepository.delete(userEntity);
    }

    @Override
    public void deleteById(UUID id) {
        jpaUserRepository.deleteById(id);
    }
}
