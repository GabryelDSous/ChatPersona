package dev.gabryel.chatpersona.user.application.security;

public interface PasswordHash {
    String hash(String password);
    boolean matches(String rawPassword, String hashedPassword);
}
