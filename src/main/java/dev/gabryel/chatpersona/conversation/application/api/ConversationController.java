package dev.gabryel.chatpersona.conversation.application.api;

import dev.gabryel.chatpersona.conversation.application.dto.*;
import dev.gabryel.chatpersona.conversation.application.usecase.*;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin("*")
@RestController
@RequestMapping("/conversations")
public class ConversationController {
    private final StartConversationUseCase startConversationUseCase;
    private final ListMyConversationUseCase listMyConversationUseCase;
    private final GetConversationByIdUseCase getConversationByIdUseCase;
    private final DeleteConversationUseCase deleteConversationUseCase;
    private final SendMessageUseCase sendMessageUseCase;
    private final UpdateMessageUseCase updateMessageUseCase;
    private final DeleteMessageUseCase deleteMessageUseCase;

    public ConversationController(StartConversationUseCase startConversationUseCase, ListMyConversationUseCase listMyConversationUseCase, GetConversationByIdUseCase getConversationByIdUseCase, DeleteConversationUseCase deleteConversationUseCase, SendMessageUseCase sendMessageUseCase, UpdateMessageUseCase updateMessageUseCase, DeleteMessageUseCase deleteMessageUseCase) {
        this.startConversationUseCase = startConversationUseCase;
        this.listMyConversationUseCase = listMyConversationUseCase;
        this.getConversationByIdUseCase = getConversationByIdUseCase;
        this.deleteConversationUseCase = deleteConversationUseCase;
        this.sendMessageUseCase = sendMessageUseCase;
        this.updateMessageUseCase = updateMessageUseCase;
        this.deleteMessageUseCase = deleteMessageUseCase;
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

    @PostMapping("/{id}/messages")
    public ResponseEntity<SendMessageResponse> sendMessage(@AuthenticationPrincipal AuthUser authUser,
                                                           @PathVariable("id") UUID conversationId,
                                                           @RequestBody SendMessageRequest request) {
        SendMessageResponse response = sendMessageUseCase.execute(authUser.id(), conversationId, request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/messages/{messageId}")
    public ResponseEntity<UpdateMessageResponse> updateMessage(@AuthenticationPrincipal AuthUser authUser,
                                                               @PathVariable(name = "id") UUID conversationId,
                                                               @PathVariable(name = "messageId") UUID messageId,
                                                               @RequestBody UpdateMessageRequest request) {
        UpdateMessageResponse response = updateMessageUseCase.execute(authUser.id(), conversationId, messageId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/messages/{messageId}")
    public ResponseEntity<Void> deleteMessage(@AuthenticationPrincipal AuthUser authUser,
                                                @PathVariable(name = "id") UUID conversationId,
                                                @PathVariable(name = "messageId") UUID messageId) {
        deleteMessageUseCase.execute(authUser.id(), conversationId, messageId);

        return ResponseEntity.noContent().build();
    }
}
