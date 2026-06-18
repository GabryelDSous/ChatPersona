package dev.gabryel.chatpersona.user.application.usecase;

import dev.gabryel.chatpersona.user.application.dto.UpdateNameAndEmailRequest;
import dev.gabryel.chatpersona.user.application.dto.UpdateNameAndEmailResponse;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.application.exception.InvalidCredentialsException;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.application.security.PasswordHash;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UpdateCurrentUserProfileUseCase {
    private final UserRepository userRepository;
    private final PasswordHash passwordHash;

    public UpdateCurrentUserProfileUseCase(UserRepository userRepository, PasswordHash passwordHash) {
        this.userRepository = userRepository;
        this.passwordHash = passwordHash;
    }

    public UpdateNameAndEmailResponse execute(AuthUser authUser, UpdateNameAndEmailRequest request) {
        User user = userRepository.findById(authUser.id())
                .orElseThrow(AuthUserNotFoundException::new);

        if (!passwordHash.matches(request.password(), user.getPasswordHash()))
            throw new InvalidCredentialsException();

        user.changeName(request.name());
        user.changePassword(request.email());

        User saved = userRepository.save(user);

        return new UpdateNameAndEmailResponse(saved.getName(), saved.getEmail());
    }
}
