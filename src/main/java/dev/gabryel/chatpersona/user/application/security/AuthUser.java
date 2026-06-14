package dev.gabryel.chatpersona.user.application.security;

import dev.gabryel.chatpersona.user.domain.UserRole;

import java.util.UUID;

public record AuthUser(UUID id, String email, UserRole role) {
}
