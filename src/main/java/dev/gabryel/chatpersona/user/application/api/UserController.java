package dev.gabryel.chatpersona.user.application.api;

import dev.gabryel.chatpersona.user.application.dto.*;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.application.usecase.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")
public class UserController {
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;
    private final GetCurrentUserUseCase getCurrentUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final UpdateUserImgPathUseCase updateUserImgPathUseCase;
    private final UpdateCurrentUserPasswordUseCase updatePasswordUseCase;
    private final UpdateCurrentUserProfileUseCase updateNameAndEmailUseCase;

    public UserController(RegisterUserUseCase registerUserUseCase, LoginUserUseCase loginUserUseCase, GetCurrentUserUseCase getCurrentUserUseCase, DeleteUserUseCase deleteUserUseCase, UpdateUserImgPathUseCase updateUserImgPathUseCase, UpdateCurrentUserPasswordUseCase updatePasswordUseCase, UpdateCurrentUserProfileUseCase updateNameAndEmailUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUserUseCase = loginUserUseCase;
        this.getCurrentUserUseCase = getCurrentUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.updateUserImgPathUseCase = updateUserImgPathUseCase;
        this.updatePasswordUseCase = updatePasswordUseCase;
        this.updateNameAndEmailUseCase = updateNameAndEmailUseCase;
    }

    @PostMapping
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

    @PutMapping("/password")
    public ResponseEntity<Void> updatePassword(@AuthenticationPrincipal AuthUser authUser,
                                           @RequestBody UpdatePasswordRequest request) {
        updatePasswordUseCase.execute(authUser, request);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/name-email")
    public ResponseEntity<UpdateNameAndEmailResponse> updateNameAndEmail(@AuthenticationPrincipal AuthUser authUser,
                                                                         @RequestBody UpdateNameAndEmailRequest request) {
        UpdateNameAndEmailResponse response = updateNameAndEmailUseCase.execute(authUser, request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/apt-img")
    public ResponseEntity<UpdateUserImgPathResponse> updateUserImgPath(@AuthenticationPrincipal AuthUser authUser,
                                                                       @RequestBody UpdateUserImgPathRequest request) {
        UpdateUserImgPathResponse response = updateUserImgPathUseCase.execute(authUser.id(), request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteUser(@AuthenticationPrincipal AuthUser authUser,
                                           @RequestBody DeleteUserRequest request) {
        deleteUserUseCase.execute(authUser, request);
        return ResponseEntity.noContent().build();
    }
}
