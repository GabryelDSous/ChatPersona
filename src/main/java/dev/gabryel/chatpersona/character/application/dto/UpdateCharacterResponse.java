package dev.gabryel.chatpersona.character.application.dto;

import java.util.UUID;

public record UpdateCharacterResponse(UUID id, String name, String tagline) {
}
