package image.edit;

import ch.supsi.project.backend.images.ImageType;
import ch.supsi.project.backend.images.PBMImage;
import ch.supsi.project.backend.images.PGMImage;
import ch.supsi.project.backend.images.PPMImage;
import ch.supsi.project.backend.images.edit.VisitorNegative;
import ch.supsi.project.backend.images.edit.VisitorRotate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VisitorNegativeTest {
    private VisitorNegative visitorNegative;

    @BeforeEach
    public void setUp() {
        visitorNegative = VisitorNegative.getInstance();
    }

    @Test
    public void testNegativePBMImage() {
        PBMImage pbmImage = new PBMImage(ImageType.PBM, "test.pbm", 3, 3);
        pbmImage.setPixel(0, 0, new int[]{1}); pbmImage.setPixel(1, 0, new int[]{1}); pbmImage.setPixel(2, 0, new int[]{0});
        pbmImage.setPixel(0, 1, new int[]{0}); pbmImage.setPixel(1, 1, new int[]{0}); pbmImage.setPixel(2, 1, new int[]{1});
        pbmImage.setPixel(0, 2, new int[]{1}); pbmImage.setPixel(1, 2, new int[]{0}); pbmImage.setPixel(2, 2, new int[]{1});

        visitorNegative.visit(pbmImage);


        int[][] expected = new int[3][3];
        expected[0][0]=0; expected[1][0]=0; expected[2][0]=1;
        expected[0][1]=1; expected[1][1]=1; expected[2][1]=0;
        expected[0][2]=0; expected[1][2]=1; expected[2][2]=0;

        for (int y = 0; y < pbmImage.getHeight(); y++) {
            for (int x = 0; x < pbmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pbmImage.getPixel(x, y)[0]);
            }
        }
    }

    @Test
    public void testNegativePGMImage() {
        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 3, 3);
        pgmImage.setPixel(0, 0, new int[]{10}); pgmImage.setPixel(1, 0, new int[]{20}); pgmImage.setPixel(2, 0, new int[]{30});
        pgmImage.setPixel(0, 1, new int[]{40}); pgmImage.setPixel(1, 1, new int[]{50}); pgmImage.setPixel(2, 1, new int[]{60});
        pgmImage.setPixel(0, 2, new int[]{70}); pgmImage.setPixel(1, 2, new int[]{80}); pgmImage.setPixel(2, 2, new int[]{95});

        visitorNegative.visit(pgmImage);

        int[][] expected = new int[3][3];
        expected[0][0]=245; expected[1][0]=235; expected[2][0]=225;
        expected[0][1]=215; expected[1][1]=205; expected[2][1]=195;
        expected[0][2]=185; expected[1][2]=175; expected[2][2]=160;

        for (int y = 0; y < pgmImage.getHeight(); y++) {
            for (int x = 0; x < pgmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pgmImage.getPixel(x, y)[0]);
            }
        }
    }

    @Test
    public void testNegativePPMImage() {
        PPMImage ppmImage = new PPMImage(ImageType.PPM, "test.ppm", 3, 3);
        ppmImage.setPixel(0, 0, new int[]{10, 10, 10}); ppmImage.setPixel(1, 0, new int[]{20, 20, 20}); ppmImage.setPixel(2, 0, new int[]{30, 30, 30});
        ppmImage.setPixel(0, 1, new int[]{40, 40, 40}); ppmImage.setPixel(1, 1, new int[]{50, 50, 50}); ppmImage.setPixel(2, 1, new int[]{60, 60, 60});
        ppmImage.setPixel(0, 2, new int[]{70, 70, 70}); ppmImage.setPixel(1, 2, new int[]{80, 80, 80}); ppmImage.setPixel(2, 2, new int[]{95, 95, 95});

        visitorNegative.visit(ppmImage);

        int[][][] expected = new int[3][3][3];
        expected[0][0]=new int[]{245, 245, 245}; expected[1][0]=new int[]{235, 235, 235}; expected[2][0]=new int[]{225, 225, 225};
        expected[0][1]=new int[]{215, 215, 215}; expected[1][1]=new int[]{205, 205, 205}; expected[2][1]=new int[]{195, 195, 195};
        expected[0][2]=new int[]{185, 185, 185}; expected[1][2]=new int[]{175, 175, 175}; expected[2][2]=new int[]{160, 160, 160};

        for (int y = 0; y < ppmImage.getHeight(); y++) {
            for (int x = 0; x < ppmImage.getWidth(); x++) {
                assertEquals(expected[x][y][0], ppmImage.getPixel(x, y)[0]);
                assertEquals(expected[x][y][1], ppmImage.getPixel(x, y)[1]);
                assertEquals(expected[x][y][2], ppmImage.getPixel(x, y)[2]);
            }
        }
    }
}
