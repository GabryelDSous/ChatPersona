package dev.gabryel.chatpersona.user.application.usecase;

import dev.gabryel.chatpersona.user.application.dto.GetCurrentUserResponse;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class GetCurrentUserUseCase {
    private final UserRepository userRepository;

    public GetCurrentUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public GetCurrentUserResponse execute(AuthUser authUser) {
        User user = userRepository.findById(authUser.id())
                .orElseThrow(AuthUserNotFoundException::new);
        return new GetCurrentUserResponse(
                user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getUserImgPath()
        );
    }
}
