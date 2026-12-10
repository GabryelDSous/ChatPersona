package dev.gabryel.chatpersona.character.application.command;

public record CreateCharacterCommand(String name, String tagline, String description, String greeting, byte[] imageContent, String contentType) {
}
