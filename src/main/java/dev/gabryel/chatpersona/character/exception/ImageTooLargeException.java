package dev.gabryel.chatpersona.character.exception;

public class ImageTooLargeException extends RuntimeException {
    public ImageTooLargeException() {
        super("Image exceeds the maximum allowed size of 5 MB");
    }
}
