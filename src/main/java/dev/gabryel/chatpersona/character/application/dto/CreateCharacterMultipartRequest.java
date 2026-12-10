package dev.gabryel.chatpersona.character.application.dto;

import org.springframework.web.multipart.MultipartFile;

public record CreateCharacterMultipartRequest(String name, String tagline, String description, String greeting, MultipartFile image) {
}
