package image.edit;

import ch.supsi.project.backend.images.edit.VisitorRotateRight;
import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;
import ch.supsi.project.backend.images.edit.VisitorRotateLeft;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VisitorRotateRightTest {
    private VisitorRotateRight visitorRotateRight;

    @BeforeEach
    public void setUp() {
        visitorRotateRight = VisitorRotateRight.getInstance();
    }

    @Test
    public void testRotatePBMImage() {
        PBMImage pbmImage = new PBMImage(ImageType.PBM, "test.pbm", 3, 4, 1);
        pbmImage.setPixel(0, 0, new int[]{1}); pbmImage.setPixel(1, 0, new int[]{1}); pbmImage.setPixel(2, 0, new int[]{0});
        pbmImage.setPixel(0, 1, new int[]{0}); pbmImage.setPixel(1, 1, new int[]{0}); pbmImage.setPixel(2, 1, new int[]{1});
        pbmImage.setPixel(0, 2, new int[]{1}); pbmImage.setPixel(1, 2, new int[]{0}); pbmImage.setPixel(2, 2, new int[]{1});
        pbmImage.setPixel(0, 3, new int[]{1}); pbmImage.setPixel(1, 3, new int[]{0}); pbmImage.setPixel(2, 3, new int[]{1});

        visitorRotateRight.visit(pbmImage);


        int[][] expected = new int[4][3];
        expected[0][0]=1; expected[1][0]=1; expected[2][0]=0; expected[3][0]=1;
        expected[0][1]=0; expected[1][1]=0; expected[2][1]=0; expected[3][1]=1;
        expected[0][2]=1; expected[1][2]=1; expected[2][2]=1; expected[3][2]=0;

        for (int y = 0; y < pbmImage.getHeight(); y++) {
            for (int x = 0; x < pbmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pbmImage.getPixel(x, y)[0]);
            }
        }
    }

    @Test
    public void testRotatePGMImage() {
        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 3, 3, 255);
        pgmImage.setPixel(0, 0, new int[]{10}); pgmImage.setPixel(1, 0, new int[]{20}); pgmImage.setPixel(2, 0, new int[]{30});
        pgmImage.setPixel(0, 1, new int[]{40}); pgmImage.setPixel(1, 1, new int[]{50}); pgmImage.setPixel(2, 1, new int[]{60});
        pgmImage.setPixel(0, 2, new int[]{70}); pgmImage.setPixel(1, 2, new int[]{80}); pgmImage.setPixel(2, 2, new int[]{90});

        visitorRotateRight.visit(pgmImage);

        int[][] expected = new int[3][3];
        expected[0][0]=70; expected[1][0]=40; expected[2][0]=10;
        expected[0][1]=80; expected[1][1]=50; expected[2][1]=20;
        expected[0][2]=90; expected[1][2]=60; expected[2][2]=30;

        for (int y = 0; y < pgmImage.getHeight(); y++) {
            for (int x = 0; x < pgmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pgmImage.getPixel(x, y)[0]);
            }
        }
    }

    @Test
    public void testRotatePPMImage() {
        PPMImage ppmImage = new PPMImage(ImageType.PPM, "test.ppm", 3, 3, 255);
        ppmImage.setPixel(0, 0, new int[]{255, 0, 0}); ppmImage.setPixel(1, 0, new int[]{0, 255, 0}); ppmImage.setPixel(2, 0, new int[]{0, 0, 255});
        ppmImage.setPixel(0, 1, new int[]{0, 255, 0}); ppmImage.setPixel(1, 1, new int[]{0, 0, 255}); ppmImage.setPixel(2, 1, new int[]{255, 0, 0});
        ppmImage.setPixel(0, 2, new int[]{0, 0, 255}); ppmImage.setPixel(1, 2, new int[]{255, 0, 0}); ppmImage.setPixel(2, 2, new int[]{0, 255, 0});

        visitorRotateRight.visit(ppmImage);

        int[][][] expected = new int[3][3][3];
        expected[0][0]=new int[]{0, 0, 255}; expected[1][0]=new int[]{0, 255, 0}; expected[2][0]=new int[]{255, 0, 0};
        expected[0][1]=new int[]{255, 0, 0}; expected[1][1]=new int[]{0, 0, 255}; expected[2][1]=new int[]{0, 255, 0};
        expected[0][2]=new int[]{0, 255, 0}; expected[1][2]=new int[]{255, 0, 0}; expected[2][2]=new int[]{0, 0, 255};

        for (int y = 0; y < ppmImage.getHeight(); y++) {
            for (int x = 0; x < ppmImage.getWidth(); x++) {
                assertEquals(expected[x][y][0], ppmImage.getPixel(x, y)[0]);
                assertEquals(expected[x][y][1], ppmImage.getPixel(x, y)[1]);
                assertEquals(expected[x][y][2], ppmImage.getPixel(x, y)[2]);
            }
        }
    }
}
