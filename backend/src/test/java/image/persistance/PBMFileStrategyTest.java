package image.persistance;

import ch.supsi.project.backend.images.persistance.PBMFileStrategy;
import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PBMFileStrategyTest {
    private PBMFileStrategy strategy;

    @BeforeEach
    public void setUp() {
        strategy = PBMFileStrategy.getInstance();
    }

    @Test
    void testConvertPPMToPBM() {
        PPMImage ppmImage = new PPMImage(ImageType.PPM, "test.ppm", 2, 2, 255);
        ppmImage.setPixel(0, 0, new int[]{255, 0, 0});   // Red
        ppmImage.setPixel(1, 0, new int[]{0, 255, 0});   // Green
        ppmImage.setPixel(0, 1, new int[]{0, 0, 255});   // Blue
        ppmImage.setPixel(1, 1, new int[]{255, 255, 255}); // White

        PBMImage pbmImage = strategy.convert(ppmImage);

        assertEquals(2, pbmImage.getWidth());
        assertEquals(2, pbmImage.getHeight());

        assertEquals(0, pbmImage.getPixel(0, 0)[0]);   // Red -> 0
        assertEquals(1, pbmImage.getPixel(1, 0)[0]);   // Green -> 1
        assertEquals(0, pbmImage.getPixel(0, 1)[0]);   // Blue -> 0
        assertEquals(1, pbmImage.getPixel(1, 1)[0]);   // White -> 1
    }

    @Test
    void testConvertPGMToPBM() {
        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 2, 2, 255);
        pgmImage.setPixel(0, 0, new int[]{100});
        pgmImage.setPixel(1, 0, new int[]{150});
        pgmImage.setPixel(0, 1, new int[]{200});
        pgmImage.setPixel(1, 1, new int[]{50});

        PBMImage pbmImage = strategy.convert(pgmImage);

        assertEquals(2, pbmImage.getWidth());
        assertEquals(2, pbmImage.getHeight());

        assertEquals(0, pbmImage.getPixel(0, 0)[0]);   // 100 -> 0
        assertEquals(1, pbmImage.getPixel(1, 0)[0]);   // 150 -> 1
        assertEquals(1, pbmImage.getPixel(0, 1)[0]);   // 200 -> 1
        assertEquals(0, pbmImage.getPixel(1, 1)[0]);   // 50 -> 0
    }

    @Test
    void testConvertPBMToPBM() {
        PBMImage pbmImage = new PBMImage(ImageType.PBM, "test.pbm", 2, 2, 255);
        pbmImage.setPixel(0, 0, new int[]{1}); // White
        pbmImage.setPixel(1, 0, new int[]{0}); // Black
        pbmImage.setPixel(0, 1, new int[]{1}); // White
        pbmImage.setPixel(1, 1, new int[]{0}); // Black

        PBMImage convertedImage = strategy.convert(pbmImage);

        assertEquals(pbmImage, convertedImage);

        assertEquals(1, convertedImage.getPixel(0, 0)[0]); // White
        assertEquals(0, convertedImage.getPixel(1, 0)[0]); // Black
        assertEquals(1, convertedImage.getPixel(0, 1)[0]); // White
        assertEquals(0, convertedImage.getPixel(1, 1)[0]); // Black
    }
}
