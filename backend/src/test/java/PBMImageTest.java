import ch.supsi.project.backend.images.ImageType;
import ch.supsi.project.backend.images.PBMImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

public class PBMImageTest {

    @Test
    void testGetAndSetPixels(){
        PBMImage pbmImage = new PBMImage(ImageType.PBM, "test.pbm", 3, 3);

        pbmImage.setPixel(1, 1, new int[]{0});
        Assertions.assertEquals(0, pbmImage.getPixel(1, 1)[0]);

        pbmImage.setPixel(2, 2, new int[]{1});
        Assertions.assertEquals(1, pbmImage.getPixel(2, 2)[0]);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {pbmImage.setPixel(3, 3, new int[]{2});});
    }
}
