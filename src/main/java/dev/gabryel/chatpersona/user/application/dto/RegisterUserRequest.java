package dev.gabryel.chatpersona.user.application.dto;

public record RegisterUserRequest(String name, String email, String password, String userImgPath) {
}
