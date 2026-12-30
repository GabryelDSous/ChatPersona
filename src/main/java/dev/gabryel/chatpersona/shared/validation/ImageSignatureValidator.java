package dev.gabryel.chatpersona.shared.validation;

import org.springframework.stereotype.Component;

@Component
public class ImageSignatureValidator implements ImageValidator {

    private static final byte[] PNG_SIGNATURE = {
            (byte) 0x89, 0x50, 0x4E, 0x47,
            0x0D, 0x0A, 0x1A, 0x0A
    };

    private static final byte[] JPEG_SIGNATURE = {
            (byte) 0xFF, (byte) 0xD8, (byte) 0xFF
    };

    @Override
    public String detectContentType(byte[] image) {
        if (image == null || image.length == 0)
            return null;

        if (isPng(image)) return "image/png";
        if (isJpeg(image)) return "image/jpeg";

        return null;
    }

    private boolean isPng(byte[] image) {
        return startsWith(image, PNG_SIGNATURE, 0);
    }

    private boolean isJpeg(byte[] image) {
        return startsWith(image, JPEG_SIGNATURE, 0);
    }

    private static boolean startsWith(
            byte[] image,
            byte[] signature,
            int offset
    ) {
        if (image.length < offset + signature.length) {
            return false;
        }

        for (int i = 0; i < signature.length; i++) {
            if (image[offset + i] != signature[i]) {
                return false;
            }
        }

        return true;
    }
}
