package dev.gabryel.chatpersona.user.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<User> findById(UUID id);
    List<User> findByName(String name);
    Optional<User> findByEmail(String email);
    List<User> findUsersByIds(List<UUID> ids);

    User save(User user);

    void delete(User user);
    void deleteById(UUID id);

}
