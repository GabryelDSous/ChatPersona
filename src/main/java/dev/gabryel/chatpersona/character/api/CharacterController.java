package dev.gabryel.chatpersona.character.api;

import dev.gabryel.chatpersona.character.application.command.CreateCharacterCommand;
import dev.gabryel.chatpersona.character.application.dto.*;
import dev.gabryel.chatpersona.character.application.usecase.*;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@CrossOrigin("*")
@RestController
@RequestMapping("/characters")
public class CharacterController {
    private final CreateCharacterUseCase createCharacterUseCase;
    private final FindAllCharacterUseCase findAllCharacterUseCase;
    private final FindCharactersByNameUseCase getCharacterUseCase;
    private final ListMyCharactersUseCase listMyCharactersUseCase;
    private final GetCharacterByIdUseCase getCharacterByIdUseCase;
    private final UpdateCharacterUseCase updateCharacterUseCase;
    private final DeleteCharacterUseCase deleteCharacterUseCase;

    public CharacterController(CreateCharacterUseCase createCharacterUseCase, FindAllCharacterUseCase findAllCharacterUseCase, FindCharactersByNameUseCase getCharacterUseCase, ListMyCharactersUseCase listMyCharactersUseCase, GetCharacterByIdUseCase getCharacterByIdUseCase, UpdateCharacterUseCase updateCharacterUseCase, DeleteCharacterUseCase deleteCharacterUseCase) {
        this.createCharacterUseCase = createCharacterUseCase;
        this.findAllCharacterUseCase = findAllCharacterUseCase;
        this.getCharacterUseCase = getCharacterUseCase;
        this.listMyCharactersUseCase = listMyCharactersUseCase;
        this.getCharacterByIdUseCase = getCharacterByIdUseCase;
        this.updateCharacterUseCase = updateCharacterUseCase;
        this.deleteCharacterUseCase = deleteCharacterUseCase;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CreateCharacterResponse> createCharacter(@AuthenticationPrincipal AuthUser authUser,
                                                                   @ModelAttribute CreateCharacterMultipartRequest request) {
        byte[] imageBytes = null;
        String contentType = null;

        if (request.image() != null && !request.image().isEmpty()) {
            contentType = request.image().getContentType();
            try {
                imageBytes = request.image().getBytes();
            } catch (IOException e) {
                throw new RuntimeException("Failed to read uploaded character image", e);
            }
        }
        CreateCharacterCommand createCharacterCommand = new CreateCharacterCommand(
                request.name(), request.tagline(), request.description(), request.greeting(), imageBytes, contentType
        );
        CreateCharacterResponse response = createCharacterUseCase.execute(authUser.id(), createCharacterCommand);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<FindAllCharacterResponse>> findAllCharacters() {
        List<FindAllCharacterResponse> characters = findAllCharacterUseCase.execute();
        return ResponseEntity.ok(characters);
    }

    @GetMapping
    public ResponseEntity<List<SearchCharacterResponse>> getCharacters(@RequestParam String name) {
        List<SearchCharacterResponse> response = getCharacterUseCase.execute(name);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<List<SearchCharacterResponse>> listMyCharacters(@AuthenticationPrincipal AuthUser authUser) {
        List<SearchCharacterResponse> response = listMyCharactersUseCase.execute(authUser.id());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetCharacterResponse> getCharacterById(@PathVariable("id") UUID id) {
        GetCharacterResponse response = getCharacterByIdUseCase.execute(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateCharacterResponse> updateCharacter(@AuthenticationPrincipal AuthUser authUser,
                                                                   @PathVariable("id") UUID id,
                                                                   @RequestBody UpdateCharacterRequest request) {
        UpdateCharacterResponse response = updateCharacterUseCase.execute(authUser.id(), id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharacter(@AuthenticationPrincipal AuthUser authUser,
                                                @PathVariable("id") UUID id) {
        deleteCharacterUseCase.execute(authUser.id(), id);
        return ResponseEntity.noContent().build();
    }
}
