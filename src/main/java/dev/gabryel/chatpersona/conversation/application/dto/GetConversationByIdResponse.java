package dev.gabryel.chatpersona.conversation.application.dto;

import dev.gabryel.chatpersona.conversation.domain.Message;

import java.util.List;
import java.util.UUID;

public record GetConversationByIdResponse(UUID conversationId, String characterName, List<Message> messages) {
}
