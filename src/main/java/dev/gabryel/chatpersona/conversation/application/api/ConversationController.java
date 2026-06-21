package dev.gabryel.chatpersona.conversation.application.api;

import dev.gabryel.chatpersona.conversation.application.dto.ListMyConversationResponse;
import dev.gabryel.chatpersona.conversation.application.dto.StartConversationRequest;
import dev.gabryel.chatpersona.conversation.application.dto.StartConversationResponse;
import dev.gabryel.chatpersona.conversation.application.usecase.ListMyConversationUseCase;
import dev.gabryel.chatpersona.conversation.application.usecase.StartConversationUseCase;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conversations")
public class ConversationController {
    private final StartConversationUseCase startConversationUseCase;
    private final ListMyConversationUseCase listMyConversationUseCase;

    public ConversationController(StartConversationUseCase startConversationUseCase, ListMyConversationUseCase listMyConversationUseCase) {
        this.startConversationUseCase = startConversationUseCase;
        this.listMyConversationUseCase = listMyConversationUseCase;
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
}
