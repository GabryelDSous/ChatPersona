package dev.gabryel.chatpersona.conversation.application.ai;

import java.util.List;

public record ChatContext(String characterName,
                          String characterDescription,
                          List<AiMessage> history,
                          String userMessage) {
}
