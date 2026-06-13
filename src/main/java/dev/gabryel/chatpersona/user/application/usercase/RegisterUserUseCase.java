package dev.gabryel.chatpersona.user.application.usercase;

import dev.gabryel.chatpersona.user.application.dto.RegisterUserRequest;
import dev.gabryel.chatpersona.user.application.dto.RegisterUserResponse;
import dev.gabryel.chatpersona.user.application.exception.EmailAlreadyExists;
import dev.gabryel.chatpersona.user.application.security.PasswordHash;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class RegisterUserUseCase {
    private final UserRepository userRepository;
    private final PasswordHash passwordHash;

    public RegisterUserUseCase(UserRepository userRepository, PasswordHash passwordHash) {
        this.userRepository = userRepository;
        this.passwordHash = passwordHash;
    }

    public RegisterUserResponse execute(RegisterUserRequest request) {
        userRepository.findByEmail(request.email())
                .ifPresent(user ->{
                    throw new EmailAlreadyExists();
                });
        User.verifyPassword(request.password());
        String hashedPassword = passwordHash.hash(request.password());
        User user = new User(
                request.name(),
                request.email(),
                hashedPassword
        );
        return new RegisterUserResponse(
                user.getId(), user.getName(), user.getName(),
                user.getRole()
        );
    }
}
