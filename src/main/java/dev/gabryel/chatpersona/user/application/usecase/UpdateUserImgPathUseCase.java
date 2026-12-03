package dev.gabryel.chatpersona.user.application.usecase;

import dev.gabryel.chatpersona.user.application.dto.UpdateUserImgPathRequest;
import dev.gabryel.chatpersona.user.application.dto.UpdateUserImgPathResponse;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UpdateUserImgPathUseCase {
    private final UserRepository userRepository;

    public UpdateUserImgPathUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UpdateUserImgPathResponse execute(UUID authUser, UpdateUserImgPathRequest request) {
        User user = userRepository.findById(authUser)
                .orElseThrow(AuthUserNotFoundException::new);
        user.changeImgPath(request.userImgPath());

        User savedUser = userRepository.save(user);
        return new UpdateUserImgPathResponse((savedUser.getUserImgPath()));
    }
}
