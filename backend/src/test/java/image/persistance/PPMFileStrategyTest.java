package image.persistance;

import ch.supsi.project.backend.images.persistance.PPMFileStrategy;
import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PPMFileStrategyTest {
    private PPMFileStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = PPMFileStrategy.getInstance();
    }

    @Test
    void testConvertPGMToPPM() {
        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 2, 2, 255);
        pgmImage.setPixel(0, 0, new int[]{100});
        pgmImage.setPixel(1, 0, new int[]{150});
        pgmImage.setPixel(0, 1, new int[]{200});
        pgmImage.setPixel(1, 1, new int[]{50});

        PPMImage ppmImage = strategy.convert(pgmImage);

        assertEquals(2, ppmImage.getWidth());
        assertEquals(2, ppmImage.getHeight());

        assertArrayEquals(new int[]{100, 100, 100}, ppmImage.getPixel(0, 0));
        assertArrayEquals(new int[]{150, 150, 150}, ppmImage.getPixel(1, 0));
        assertArrayEquals(new int[]{200, 200, 200}, ppmImage.getPixel(0, 1));
        assertArrayEquals(new int[]{50, 50, 50}, ppmImage.getPixel(1, 1));
    }

    @Test
    void testConvertPBMToPPM() {
        PBMImage pbmImage = new PBMImage(ImageType.PBM, "test.pbm", 2, 2, 1);
        pbmImage.setPixel(0, 0, new int[]{1}); // White pixel
        pbmImage.setPixel(1, 0, new int[]{0}); // Black pixel
        pbmImage.setPixel(0, 1, new int[]{1}); // White pixel
        pbmImage.setPixel(1, 1, new int[]{0}); // Black pixel

        PPMImage ppmImage = strategy.convert(pbmImage);

        assertEquals(2, ppmImage.getWidth());
        assertEquals(2, ppmImage.getHeight());

        assertArrayEquals(new int[]{255, 255, 255}, ppmImage.getPixel(0, 0)); // White
        assertArrayEquals(new int[]{0, 0, 0}, ppmImage.getPixel(1, 0));       // Black
        assertArrayEquals(new int[]{255, 255, 255}, ppmImage.getPixel(0, 1)); // White
        assertArrayEquals(new int[]{0, 0, 0}, ppmImage.getPixel(1, 1));       // Black
    }

    @Test
    void testConvertPPMToPPM() {
        PPMImage ppmImage = new PPMImage(ImageType.PPM, "test.ppm", 2, 2, 1);
        ppmImage.setPixel(0, 0, new int[]{255, 0, 0});   // Red pixel
        ppmImage.setPixel(1, 0, new int[]{0, 255, 0});   // Green pixel
        ppmImage.setPixel(0, 1, new int[]{0, 0, 255});   // Blue pixel
        ppmImage.setPixel(1, 1, new int[]{255, 255, 0}); // Yellow pixel

        PPMImage convertedImage = strategy.convert(ppmImage);

        assertEquals(ppmImage, convertedImage);

        assertArrayEquals(new int[]{255, 0, 0}, convertedImage.getPixel(0, 0));   // Red
        assertArrayEquals(new int[]{0, 255, 0}, convertedImage.getPixel(1, 0));   // Green
        assertArrayEquals(new int[]{0, 0, 255}, convertedImage.getPixel(0, 1));   // Blue
        assertArrayEquals(new int[]{255, 255, 0}, convertedImage.getPixel(1, 1)); // Yellow
    }
}
