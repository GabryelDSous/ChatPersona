package dev.gabryel.chatpersona.conversation.application.dto;

import java.util.UUID;

public record SendMessageResponse(UUID messageId, String answer) {
}
