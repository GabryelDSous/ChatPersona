package dev.gabryel.chatpersona.character.exception;

public class UnsupportedImageTypeException extends RuntimeException {
    public UnsupportedImageTypeException() {
        super("Unsupported image type. Allowed formats: JPEG, PNG and WebP.");
    }
}
