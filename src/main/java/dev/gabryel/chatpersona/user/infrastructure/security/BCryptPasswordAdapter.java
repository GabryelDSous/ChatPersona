package dev.gabryel.chatpersona.user.infrastructure.security;

import dev.gabryel.chatpersona.user.application.security.PasswordHash;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordAdapter implements PasswordHash {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    @Override
    public String hash(String password) {
        return encoder.encode(password);
    }

    @Override
    public boolean matches(String rawPassword, String hashedPassword) {
        return encoder.matches(rawPassword, hashedPassword);
    }
}
