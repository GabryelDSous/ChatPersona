package dev.gabryel.chatpersona.conversation.application.dto;

import java.util.UUID;

public record ListMyConversationResponse(UUID conversationId, String characterName) {
}
