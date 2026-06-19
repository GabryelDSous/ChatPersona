package dev.gabryel.chatpersona.character.api;

import dev.gabryel.chatpersona.character.application.dto.CreateCharacterRequest;
import dev.gabryel.chatpersona.character.application.dto.CreateCharacterResponse;
import dev.gabryel.chatpersona.character.application.dto.FindCharactersByNameResponse;
import dev.gabryel.chatpersona.character.application.usecase.CreateCharacterUseCase;
import dev.gabryel.chatpersona.character.application.usecase.FindCharactersByNameUseCase;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/character")
public class CharacterController {
    private final CreateCharacterUseCase createCharacterUseCase;
    private final FindCharactersByNameUseCase getCharacterUseCase;

    public CharacterController(CreateCharacterUseCase createCharacterUseCase, FindCharactersByNameUseCase getCharacterUseCase) {
        this.createCharacterUseCase = createCharacterUseCase;
        this.getCharacterUseCase = getCharacterUseCase;
    }

    @PostMapping("/create")
    public ResponseEntity<CreateCharacterResponse> createCharacter(@AuthenticationPrincipal AuthUser authUser,
                                                                   @RequestBody CreateCharacterRequest request) {
        CreateCharacterResponse response = createCharacterUseCase.execute(authUser.id(), request);
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<List<FindCharactersByNameResponse>> getCharacters(@RequestParam String name) {
        List<FindCharactersByNameResponse> response = getCharacterUseCase.execute(name);
        return ResponseEntity.ok(response);
    }
}
