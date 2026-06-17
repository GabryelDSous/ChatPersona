package dev.gabryel.chatpersona.user.application.api;

import dev.gabryel.chatpersona.user.application.dto.*;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.application.usercase.DeleteUserUseCase;
import dev.gabryel.chatpersona.user.application.usercase.GetCurrentUserUseCase;
import dev.gabryel.chatpersona.user.application.usercase.LoginUserUseCase;
import dev.gabryel.chatpersona.user.application.usercase.RegisterUserUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;
    private final GetCurrentUserUseCase getCurrentUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;

    public UserController(RegisterUserUseCase registerUserUseCase, LoginUserUseCase loginUserUseCase, GetCurrentUserUseCase getCurrentUserUseCase, DeleteUserUseCase deleteUserUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUserUseCase = loginUserUseCase;
        this.getCurrentUserUseCase = getCurrentUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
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

    @GetMapping("/me")
    public ResponseEntity<GetCurrentUserResponse> getCurrentUser(@AuthenticationPrincipal AuthUser authUser) {
        GetCurrentUserResponse response = getCurrentUserUseCase.execute(authUser);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteUser(@AuthenticationPrincipal AuthUser authUser,
                                           @RequestBody DeleteUserRequest request) {
        deleteUserUseCase.execute(authUser, request);
        return ResponseEntity.noContent().build();
    }
}
