package dev.gabryel.chatpersona.conversation.application.api;

import dev.gabryel.chatpersona.conversation.application.dto.*;
import dev.gabryel.chatpersona.conversation.application.usecase.DeleteConversationUseCase;
import dev.gabryel.chatpersona.conversation.application.usecase.GetConversationByIdUseCase;
import dev.gabryel.chatpersona.conversation.application.usecase.ListMyConversationUseCase;
import dev.gabryel.chatpersona.conversation.application.usecase.StartConversationUseCase;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/conversations")
public class ConversationController {
    private final StartConversationUseCase startConversationUseCase;
    private final ListMyConversationUseCase listMyConversationUseCase;
    private final GetConversationByIdUseCase getConversationByIdUseCase;
    private final DeleteConversationUseCase deleteConversationUseCase;

    public ConversationController(StartConversationUseCase startConversationUseCase, ListMyConversationUseCase listMyConversationUseCase, GetConversationByIdUseCase getConversationByIdUseCase, DeleteConversationUseCase deleteConversationUseCase) {
        this.startConversationUseCase = startConversationUseCase;
        this.listMyConversationUseCase = listMyConversationUseCase;
        this.getConversationByIdUseCase = getConversationByIdUseCase;
        this.deleteConversationUseCase = deleteConversationUseCase;
    }

    @PostMapping
    public ResponseEntity<StartConversationResponse> startConversation(@AuthenticationPrincipal AuthUser authUser,
                                                                       @RequestBody StartConversationRequest request) {
        StartConversationResponse response = startConversationUseCase.execute(authUser.id(), request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<List<ListMyConversationResponse>> listMyConversations(@AuthenticationPrincipal AuthUser authUser) {
        List<ListMyConversationResponse> responses = listMyConversationUseCase.execute(authUser.id());

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetConversationByIdResponse> getConversationById(@AuthenticationPrincipal AuthUser authUser,
                                                                           @PathVariable("id") UUID conversationId) {
        GetConversationByIdResponse response = getConversationByIdUseCase.execute(authUser.id(), conversationId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConversation(@AuthenticationPrincipal AuthUser authUser,
                                                   @PathVariable("id") UUID conversationId) {
        deleteConversationUseCase.execute(authUser.id(), conversationId);
        return ResponseEntity.noContent().build();
    }
}
