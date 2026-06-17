package dev.gabryel.chatpersona.user.application.dto;

public record UpdatePasswordRequest(String currentPassword, String newPassword) {
}
