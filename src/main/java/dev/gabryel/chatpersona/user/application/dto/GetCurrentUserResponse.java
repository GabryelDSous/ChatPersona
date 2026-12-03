package dev.gabryel.chatpersona.user.application.dto;

import dev.gabryel.chatpersona.user.domain.UserRole;

import java.util.UUID;

public record GetCurrentUserResponse(UUID id, String name, String email, UserRole role, String userImgPath) {
}
