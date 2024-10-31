package image.type;

import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PPMImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PPMImageTest {
    @Test
    void testSetAndGetPixels(){
        PPMImage ppmImage = new PPMImage(ImageType.PPM, "test.ppm", 3,3, 255);

        ppmImage.setPixel(0,0, new int[]{100, 150, 200});
        int[] pixel = ppmImage.getPixel(0,0);
        Assertions.assertArrayEquals(new int[]{100, 150, 200}, pixel);

        Assertions.assertThrows(IllegalArgumentException.class, () -> ppmImage.setPixel(1,1, new int[]{256, 150, 200}));
        Assertions.assertThrows(IllegalArgumentException.class, () -> ppmImage.setPixel(1,1, new int[]{256, 150}));
    }
}
