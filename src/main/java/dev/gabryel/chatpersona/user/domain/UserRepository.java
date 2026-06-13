package dev.gabryel.chatpersona.user.domain.repository;

import dev.gabryel.chatpersona.user.domain.UserRole;
import dev.gabryel.chatpersona.user.domain.entity.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    List<User> findByName(String name);
    Optional<User> findByEmail(String email);
    List<User> findByRole(UserRole role);

    User save(User user);

    void delete(User user);
    void deleteById(UUID id);

}
