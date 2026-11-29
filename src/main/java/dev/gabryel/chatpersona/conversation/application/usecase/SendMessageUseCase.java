package dev.gabryel.chatpersona.conversation.application.usecase;

import dev.gabryel.chatpersona.character.domain.Character;
import dev.gabryel.chatpersona.character.domain.CharacterRepository;
import dev.gabryel.chatpersona.character.exception.CharacterNotFoundException;
import dev.gabryel.chatpersona.conversation.application.ai.AiChatGateway;
import dev.gabryel.chatpersona.conversation.application.ai.AiMessage;
import dev.gabryel.chatpersona.conversation.application.ai.ChatContext;
import dev.gabryel.chatpersona.conversation.application.dto.SendMessageRequest;
import dev.gabryel.chatpersona.conversation.application.dto.SendMessageResponse;
import dev.gabryel.chatpersona.conversation.application.exception.ConversationNotFoundException;
import dev.gabryel.chatpersona.conversation.application.exception.UserNotConversationOwnerException;
import dev.gabryel.chatpersona.conversation.domain.*;
import dev.gabryel.chatpersona.user.application.exception.AuthUserNotFoundException;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Component
public class SendMessageUseCase {
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final CharacterRepository characterRepository;
    private final MessageRepository messageRepository;
    private final AiChatGateway aiChatGateway;

    public SendMessageUseCase(ConversationRepository conversationRepository, UserRepository userRepository, CharacterRepository characterRepository, MessageRepository messageRepository, AiChatGateway aiChatGateway) {
        this.conversationRepository = conversationRepository;
        this.userRepository = userRepository;
        this.characterRepository = characterRepository;
        this.messageRepository = messageRepository;
        this.aiChatGateway = aiChatGateway;
    }

    @Transactional
    public SendMessageResponse execute(UUID authUserId, UUID conversationId, SendMessageRequest request) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(ConversationNotFoundException::new);
        User user = userRepository.findById(authUserId).orElseThrow(AuthUserNotFoundException::new);

        if (!conversation.getUserId().equals(authUserId))
            throw new UserNotConversationOwnerException();

        Character character = characterRepository.findById(conversation.getCharacterId())
                .orElseThrow(CharacterNotFoundException::new);

        List<AiMessage> history = messageRepository.findByConversationId(conversationId).stream()
                .map(message -> new AiMessage(message.getRole(), message.getContent())).toList();

        String userMessageContent = request.content();

        ChatContext context = new ChatContext(
                character.getName(), user.getName(), character.getDescription(),
                history, userMessageContent
        );

        String answer = aiChatGateway.generateAnswer(context);

        Message userMessage = new Message(
                UUID.randomUUID(), conversationId,
                MessageRole.USER, userMessageContent,
                Instant.now(), Instant.now()
        );

        Message assistantMessage = new Message(
                UUID.randomUUID(), conversationId,
                MessageRole.ASSISTANT, answer,
                Instant.now(), Instant.now()
        );

        List<Message> messages = List.of(userMessage, assistantMessage);
        messageRepository.saveAll(messages);

        return new SendMessageResponse(assistantMessage.getId(), assistantMessage.getContent());
    }
}
