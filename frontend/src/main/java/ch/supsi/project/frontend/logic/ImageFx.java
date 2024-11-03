package ch.supsi.project.frontend.logic;
import ch.supsi.project.backend.images.type.ImageFile;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;

public class ImageFx {
    // This method can be added to your ImageFile class or a subclass.
    public static WritableImage toWritableImage(ImageFile imageFile) {
        WritableImage writableImage = new WritableImage(imageFile.getWidth(), imageFile.getHeight());
        PixelWriter pixelWriter = writableImage.getPixelWriter();

        for (int y = 0; y < imageFile.getHeight(); y++) {
            for (int x = 0; x < imageFile.getWidth(); x++) {
                int[] pixel = imageFile.getPixel(x, y);

                int argb;

                if (pixel.length == 1) { // Grayscale or black-and-white
                    int value = pixel[0];

                    if (value == 0 || value == 1) {
                        // Black-and-white image: 0 is black, 1 is white
                        argb = (255 << 24) | (value * 255 << 16) | (value * 255 << 8) | (value * 255);
                    } else {
                        // Grayscale image: 0-255 maps to shades of gray
                        argb = (255 << 24) | (value << 16) | (value << 8) | value;
                    }

                } else if (pixel.length == 3) { // RGB color image
                    int r = pixel[0];
                    int g = pixel[1];
                    int b = pixel[2];

                    // Normalize color values if needed
                    if (imageFile.getMaxColor() != 255) {
                        r = (r * 255) / imageFile.getMaxColor();
                        g = (g * 255) / imageFile.getMaxColor();
                        b = (b * 255) / imageFile.getMaxColor();
                    }

                    // Create ARGB value (fully opaque)
                    argb = (255 << 24) | (r << 16) | (g << 8) | b;
                } else {
                    // Unexpected pixel format, default to black
                    argb = (255 << 24);
                }

                pixelWriter.setArgb(x, y, argb);
            }
        }
        return writableImage;
    }
}