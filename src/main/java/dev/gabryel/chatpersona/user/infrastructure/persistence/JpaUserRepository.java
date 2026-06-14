package dev.gabryel.chatpersona.user.infrastructure.persistence;

import dev.gabryel.chatpersona.user.domain.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByEmail(String email);
    List<UserEntity> findByNameContainingIgnoreCase(String name);
    List<UserEntity> findByRole(UserRole role);
}
