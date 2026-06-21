package dev.gabryel.chatpersona.conversation.application.api;

import dev.gabryel.chatpersona.conversation.application.dto.StartConversationRequest;
import dev.gabryel.chatpersona.conversation.application.dto.StartConversationResponse;
import dev.gabryel.chatpersona.conversation.application.usecase.StartConversationUseCase;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/conversation")
public class ConversationController {
    private final StartConversationUseCase startConversationUseCase;

    public ConversationController(StartConversationUseCase startConversationUseCase) {
        this.startConversationUseCase = startConversationUseCase;
    }

    @PostMapping
    public ResponseEntity<StartConversationResponse> startConversation(@AuthenticationPrincipal AuthUser authUser,
                                                                       @RequestBody StartConversationRequest request) {
        StartConversationResponse response = startConversationUseCase.execute(authUser.id(), request);
        return ResponseEntity.ok(response);
    }
}
