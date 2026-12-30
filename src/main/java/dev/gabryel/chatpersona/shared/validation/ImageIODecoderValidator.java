package dev.gabryel.chatpersona.shared.validation;

import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;

@Component
public class ImageIODecoderValidator implements ImageContentValidator {
    private static final int MAX_WIDTH = 4096;
    private static final int MAX_HEIGHT = 4096;
    private static final long MAX_PIXELS = 16_000_000L;

    @Override
    public boolean isValid(byte[] image) {
        if (image == null || image.length == 0)
            return false;

        try (
                ByteArrayInputStream inputStream = new ByteArrayInputStream(image);
                ImageInputStream imageInput = ImageIO.createImageInputStream(inputStream)
        ) {

            if (imageInput == null) return false;

            Iterator<ImageReader> readers = ImageIO.getImageReaders(imageInput);

            if (!readers.hasNext()) return false;

            ImageReader reader = readers.next();

            try {
                reader.setInput(imageInput);

                int width = reader.getWidth(0);
                int height = reader.getHeight(0);
                long pixelCount = (long) width * height;

                if (width <= 0 || height <= 0
                        || width > MAX_WIDTH
                        || height > MAX_HEIGHT
                        || pixelCount > MAX_PIXELS) return false;
                BufferedImage decodedImage = reader.read(0);

                return decodedImage != null;
            } finally {
                reader.dispose();
            }
        } catch (IOException e) {
            return false;
        }
    }
}
