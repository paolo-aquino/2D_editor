package image.type;

import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PGMImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PGMImageTest {
    @Test
    void testGetAndSetPixels(){
        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 3,3, 255);

        pgmImage.setPixel(0,0, new int[]{100});
        Assertions.assertEquals(100, pgmImage.getPixel(0,0)[0]);

        pgmImage.setPixel(2,2, new int[]{255});
        Assertions.assertEquals(255, pgmImage.getPixel(2,2)[0]);

        Assertions.assertThrows(IllegalArgumentException.class, () -> pgmImage.setPixel(1,1, new int[]{256}));
    }
}
