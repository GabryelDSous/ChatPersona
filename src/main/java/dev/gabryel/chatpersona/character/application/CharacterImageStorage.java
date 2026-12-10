package dev.gabryel.chatpersona.character.application;

public interface CharacterImageStorage {
    String store(byte[] imageContent, String contentType);
}
