package dev.gabryel.chatpersona.user.application.usercase;

import dev.gabryel.chatpersona.user.application.dto.LoginUserRequest;
import dev.gabryel.chatpersona.user.application.dto.LoginUserResponse;
import dev.gabryel.chatpersona.user.application.exception.InvalidCredentialsException;
import dev.gabryel.chatpersona.user.application.security.PasswordHash;
import dev.gabryel.chatpersona.user.application.security.TokenProvider;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class LoginUserUseCase {
    private final TokenProvider tokenProvider;
    private final PasswordHash passwordHash;
    private final UserRepository userRepository;

    public LoginUserUseCase(TokenProvider tokenProvider, PasswordHash passwordHash, UserRepository userRepository) {
        this.tokenProvider = tokenProvider;
        this.passwordHash = passwordHash;
        this.userRepository = userRepository;
    }

    public LoginUserResponse execute(LoginUserRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(InvalidCredentialsException::new);
        if (!passwordHash.matches(request.password(), user.getPasswordHash()))
            throw new InvalidCredentialsException();
        String token = tokenProvider.generateToken(user);
        return new LoginUserResponse(token);
    }
}
