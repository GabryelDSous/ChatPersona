package dev.gabryel.chatpersona.user.application.usecase;

import dev.gabryel.chatpersona.user.application.dto.RegisterUserRequest;
import dev.gabryel.chatpersona.user.application.dto.RegisterUserResponse;
import dev.gabryel.chatpersona.user.application.exception.EmailAlreadyExistsException;
import dev.gabryel.chatpersona.user.application.security.PasswordHash;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import dev.gabryel.chatpersona.user.domain.UserRole;
import org.springframework.stereotype.Component;

import java.util.UUID;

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
                    throw new EmailAlreadyExistsException();
                });

        User.verifyPassword(request.password());
        String hashedPassword = passwordHash.hash(request.password());

        User user = new User(
                UUID.randomUUID(),
                request.name(),
                request.email(),
                hashedPassword,
                UserRole.USER,
                request.userImgPath()
        );

        User userSaved = userRepository.save(user);
        return new RegisterUserResponse(
                userSaved.getId(), userSaved.getName(), userSaved.getEmail(),
                userSaved.getRole(), userSaved.getUserImgPath()
        );
    }
}
