package dev.gabryel.chatpersona.conversation.application.ai;

import dev.gabryel.chatpersona.conversation.domain.MessageRole;

public record AiMessage(MessageRole role, String content) {
}
