package dev.gabryel.chatpersona.user.application.usercase;

import dev.gabryel.chatpersona.user.application.dto.UpdatePasswordRequest;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.application.exception.InvalidCredentialsException;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.application.security.PasswordHash;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Component;

@Component
public class UpdatePasswordUseCase {
    private final UserRepository userRepository;
    private final PasswordHash passwordHash;

    public UpdatePasswordUseCase(UserRepository userRepository, PasswordHash passwordHash) {
        this.userRepository = userRepository;
        this.passwordHash = passwordHash;
    }

    public void execute(AuthUser authUser, UpdatePasswordRequest request) {
        User user = userRepository.findById(authUser.id())
                .orElseThrow(AuthUserNotFoundException::new);

        if (!passwordHash.matches(request.currentPassword(), user.getPasswordHash()))
            throw new InvalidCredentialsException();

        User.verifyPassword(request.newPassword());

        String passwordHashed = passwordHash.hash(request.newPassword());
        user.changePassword(passwordHashed);

        userRepository.save(user);
    }
}
