package dev.gabryel.chatpersona.conversation.application.dto;

import java.time.Instant;

public record UpdateMessageResponse(String content, Instant updatedAt) {
}
