package dev.gabryel.chatpersona.character.application.dto;

public record CreateCharacterRequest(String name, String tagline, String description, String greeting) {
}
