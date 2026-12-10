package dev.gabryel.chatpersona.character.infrastructure.storage;

import dev.gabryel.chatpersona.character.application.CharacterImageStorage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
public class FileSystemCharacterImageStorage implements CharacterImageStorage {
    private final String storageDirectory;

    public FileSystemCharacterImageStorage(@Value("${chatpersona.storage.character-images-dir}") String storageDirectory) {
        this.storageDirectory = storageDirectory;
    }

    @Override
    public String store(byte[] imageContent, String contentType) {
        String extension = switch (contentType) {
            case "image/jpeg" -> ".jpg";
            case "image/png" -> ".png";
            case "image/webp" -> ".webp";
            default -> throw new IllegalArgumentException("Unsupported image content type: " + contentType);
        };
        String filename = UUID.randomUUID().toString() + extension;

        Path directory = Paths.get(storageDirectory);
        Path filePath = directory.resolve(filename);

        try {
            Files.createDirectories(directory);
            Files.write(filePath, imageContent);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store character image", e);
        }

        return filename;
    }
}
