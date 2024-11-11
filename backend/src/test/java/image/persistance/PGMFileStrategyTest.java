package image.persistance;

import ch.supsi.project.backend.images.persistance.PGMFileStrategy;
import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PGMFileStrategyTest {
    private PGMFileStrategy strategy;

    @BeforeEach
    public void setUp() {
        strategy = PGMFileStrategy.getInstance();
    }

    @Test
    void testConvertPPMToPGM() {
        PPMImage ppmImage = new PPMImage(ImageType.PPM, "test.ppm", 2, 2, 255);
        ppmImage.setPixel(0, 0, new int[]{255, 0, 0});   // Red
        ppmImage.setPixel(1, 0, new int[]{0, 255, 0});   // Green
        ppmImage.setPixel(0, 1, new int[]{0, 0, 255});   // Blue
        ppmImage.setPixel(1, 1, new int[]{255, 255, 255}); // White

        PGMImage pgmImage = strategy.convert(ppmImage);

        assertEquals(2, pgmImage.getWidth());
        assertEquals(2, pgmImage.getHeight());

        assertEquals(76, pgmImage.getPixel(0, 0)[0]);   // Red -> Grayscale
        assertEquals(149, pgmImage.getPixel(1, 0)[0]);  // Green -> Grayscale
        assertEquals(29, pgmImage.getPixel(0, 1)[0]);   // Blue -> Grayscale
        assertEquals(255, pgmImage.getPixel(1, 1)[0]);  // White -> Grayscale
    }

    @Test
    void testConvertPBMToPGM() {
        PBMImage pbmImage = new PBMImage(ImageType.PBM, "test.pbm", 2, 2, 255);
        pbmImage.setPixel(0, 0, new int[]{1}); // White
        pbmImage.setPixel(1, 0, new int[]{0}); // Black
        pbmImage.setPixel(0, 1, new int[]{1}); // White
        pbmImage.setPixel(1, 1, new int[]{0}); // Black

        PGMImage pgmImage = strategy.convert(pbmImage);

        assertEquals(2, pgmImage.getWidth());
        assertEquals(2, pgmImage.getHeight());

        assertEquals(255, pgmImage.getPixel(0, 0)[0]); // White -> 255
        assertEquals(0, pgmImage.getPixel(1, 0)[0]);   // Black -> 0
        assertEquals(255, pgmImage.getPixel(0, 1)[0]); // White -> 255
        assertEquals(0, pgmImage.getPixel(1, 1)[0]);   // Black -> 0
    }

    @Test
    void testConvertPGMToPGM() {
        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 2, 2, 255);
        pgmImage.setPixel(0, 0, new int[]{100});
        pgmImage.setPixel(1, 0, new int[]{150});
        pgmImage.setPixel(0, 1, new int[]{200});
        pgmImage.setPixel(1, 1, new int[]{50});

        PGMImage convertedImage = strategy.convert(pgmImage);

        assertEquals(pgmImage, convertedImage);

        assertEquals(100, convertedImage.getPixel(0, 0)[0]);
        assertEquals(150, convertedImage.getPixel(1, 0)[0]);
        assertEquals(200, convertedImage.getPixel(0, 1)[0]);
        assertEquals(50, convertedImage.getPixel(1, 1)[0]);
    }
}
