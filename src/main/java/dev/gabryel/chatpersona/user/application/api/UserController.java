package dev.gabryel.chatpersona.user.application.api;

import dev.gabryel.chatpersona.user.application.dto.LoginUserRequest;
import dev.gabryel.chatpersona.user.application.dto.LoginUserResponse;
import dev.gabryel.chatpersona.user.application.dto.RegisterUserRequest;
import dev.gabryel.chatpersona.user.application.dto.RegisterUserResponse;
import dev.gabryel.chatpersona.user.application.usercase.LoginUserUseCase;
import dev.gabryel.chatpersona.user.application.usercase.RegisterUserUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;

    public UserController(RegisterUserUseCase registerUserUseCase, LoginUserUseCase loginUserUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUserUseCase = loginUserUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> registerUser(@RequestBody RegisterUserRequest request) {
        RegisterUserResponse response = registerUserUseCase.execute(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginUserResponse> loginUser(@RequestBody LoginUserRequest request) {
        LoginUserResponse response = loginUserUseCase.execute(request);
        return ResponseEntity.ok(response);
    }
}
