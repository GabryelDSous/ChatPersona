package dev.gabryel.shared.validation;

import dev.gabryel.chatpersona.shared.validation.ImageSignatureValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ImageSignatureValidatorTest {
    private final ImageSignatureValidator validator = new ImageSignatureValidator();

    @Test
    void shouldDetectPngSignature() {
        byte[] content = {
                (byte) 0x89, 0x50, 0x4E, 0x47,
                0x0D, 0x0A, 0x1A, 0x0A
        };

        assertEquals("image/png", validator.detectContentType(content));
    }

    @Test
    void shouldDetectJpegSignature() {
        byte[] content = {
                (byte) 0xFF, (byte) 0xD8, (byte) 0xFF
        };

        assertEquals("image/jpeg", validator.detectContentType(content));
    }

    @Test
    void shouldDetectWebpSignature() {
        byte[] content = {
                0x52, 0x49, 0x46, 0x46,
                0x00, 0x00, 0x00, 0x00,
                0x57, 0x45, 0x42, 0x50
        };

        assertEquals("image/webp", validator.detectContentType(content));
    }

    @Test
    void shouldRejectUnknownSignature() {
        byte[] content = {
                0x01, 0x02, 0x03, 0x04
        };

        assertNull(validator.detectContentType(content));
    }

    @Test
    void shouldRejectEmptyByteArray() {
        byte[] content = {};

        assertNull(validator.detectContentType(content));
    }

    @Test
    void shouldRejectNullInput() {
        assertNull(validator.detectContentType(null));
    }

    @Test
    void shouldRejectArrayShorterThanRequiredSignature() {
        byte[] content = {
                (byte) 0x89, 0x50, 0x4E
        };

        assertNull(validator.detectContentType(content));
    }
}