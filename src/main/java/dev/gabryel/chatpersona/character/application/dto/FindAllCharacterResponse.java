package dev.gabryel.chatpersona.character.application.dto;

import java.util.UUID;

public record FindAllCharacterResponse(UUID id, String name, String tagline, String creatorEmail) {
}
