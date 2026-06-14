package dev.gabryel.chatpersona.user.application.security;

import dev.gabryel.chatpersona.user.domain.User;

import java.util.Optional;

public interface TokenProvider {
    String generateToken(User user);
    Optional<AuthUser> validateToken(String token);
}
