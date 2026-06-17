package dev.gabryel.chatpersona.user.application.usercase;

import dev.gabryel.chatpersona.user.application.dto.DeleteUserRequest;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.application.exception.InvalidCredentialsException;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.application.security.PasswordHash;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class DeleteUserUseCase {
    private final UserRepository userRepository;
    private final PasswordHash passwordHash;

    public DeleteUserUseCase(UserRepository userRepository, PasswordHash passwordHash) {
        this.userRepository = userRepository;
        this.passwordHash = passwordHash;
    }

    public void execute(AuthUser authUser, DeleteUserRequest request) {
        User user = userRepository.findById(authUser.id())
                .orElseThrow(AuthUserNotFoundException::new);

        if (!passwordHash.matches(request.password(), user.getPasswordHash()))
            throw new InvalidCredentialsException();

        userRepository.delete(user);
    }
}
