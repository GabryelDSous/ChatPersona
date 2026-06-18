package dev.gabryel.chatpersona.character.api;

import dev.gabryel.chatpersona.character.application.dto.CreateCharacterRequest;
import dev.gabryel.chatpersona.character.application.dto.CreateCharacterResponse;
import dev.gabryel.chatpersona.character.application.usecase.CreateCharacterUseCase;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/character")
public class CharacterController {
    private final CreateCharacterUseCase createCharacterUseCase;

    public CharacterController(CreateCharacterUseCase createCharacterUseCase) {
        this.createCharacterUseCase = createCharacterUseCase;
    }

    @PostMapping("/create")
    public ResponseEntity<CreateCharacterResponse> createCharacter(@AuthenticationPrincipal AuthUser authUser,
                                                                   @RequestBody CreateCharacterRequest request) {
        CreateCharacterResponse response = createCharacterUseCase.execute(authUser.id(), request);
        return ResponseEntity.ok(response);
    }
}
