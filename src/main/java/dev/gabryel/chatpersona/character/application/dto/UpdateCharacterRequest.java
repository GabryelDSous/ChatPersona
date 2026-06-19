package dev.gabryel.chatpersona.character.application.dto;

public record UpdateCharacterRequest(String name, String tagline, String description, String greeting) {
}
