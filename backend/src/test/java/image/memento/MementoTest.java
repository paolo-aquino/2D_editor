package image.memento;

import ch.supsi.project.backend.images.edit.VisitorFlip;
import ch.supsi.project.backend.images.memento.ImageCareTaker;
import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class MementoTest {
    @Test
    public void mementoTest(){
        ImageCareTaker imageCareTaker = ImageCareTaker.getInstance();
        ImageCareTaker.getInstance().reInitialize();
    }

    @Test
    public void testMementoReinitialize() {
        ImageCareTaker imageCareTaker = ImageCareTaker.getInstance();
        VisitorFlip visitorFlip = VisitorFlip.getInstance();


        PBMImage pbmImage1 = new PBMImage(ImageType.PBM, "test.pbm", 3, 3, 1);
        pbmImage1.setPixel(0, 0, new int[]{1}); pbmImage1.setPixel(1, 0, new int[]{1}); pbmImage1.setPixel(2, 0, new int[]{0});
        pbmImage1.setPixel(0, 1, new int[]{0}); pbmImage1.setPixel(1, 1, new int[]{0}); pbmImage1.setPixel(2, 1, new int[]{1});
        pbmImage1.setPixel(0, 2, new int[]{0}); pbmImage1.setPixel(1, 2, new int[]{0}); pbmImage1.setPixel(2, 2, new int[]{1});



        imageCareTaker.saveState(pbmImage1);
        pbmImage1.setPixel(0,0,new int[]{0});
        visitorFlip.visit(pbmImage1);
        imageCareTaker.undo(pbmImage1);

        int[][] expected1 = new int[3][3];
        expected1[0][0]=1; expected1[1][0]=1; expected1[2][0]=0;
        expected1[0][1]=0; expected1[1][1]=0; expected1[2][1]=1;
        expected1[0][2]=0; expected1[1][2]=0; expected1[2][2]=1;

        for (int y = 0; y < pbmImage1.getHeight(); y++) {
            for (int x = 0; x < pbmImage1.getWidth(); x++) {
                assertEquals(expected1[x][y], pbmImage1.getPixel(x, y)[0]);
            }
        }

        ImageCareTaker.getInstance().reInitialize();



        PBMImage pbmImage2 = new PBMImage(ImageType.PBM, "test.pbm", 3, 3,1);
        pbmImage2.setPixel(0, 0, new int[]{1}); pbmImage2.setPixel(1, 0, new int[]{1}); pbmImage2.setPixel(2, 0, new int[]{0});
        pbmImage2.setPixel(0, 1, new int[]{0}); pbmImage2.setPixel(1, 1, new int[]{0}); pbmImage2.setPixel(2, 1, new int[]{1});
        pbmImage2.setPixel(0, 2, new int[]{0}); pbmImage2.setPixel(1, 2, new int[]{0}); pbmImage2.setPixel(2, 2, new int[]{1});

        imageCareTaker.saveState(pbmImage2);
        pbmImage2.setPixel(0,0,new int[]{0});
        visitorFlip.visit(pbmImage2);
        imageCareTaker.undo(pbmImage2);

        int[][] expected2 = new int[3][3];
        expected2[0][0]=1; expected2[1][0]=1; expected2[2][0]=0;
        expected2[0][1]=0; expected2[1][1]=0; expected2[2][1]=1;
        expected2[0][2]=0; expected2[1][2]=0; expected2[2][2]=1;

        for (int y = 0; y < pbmImage2.getHeight(); y++) {
            for (int x = 0; x < pbmImage2.getWidth(); x++) {
                assertEquals(expected2[x][y], pbmImage2.getPixel(x, y)[0]);
            }
        }
    }

    @Test
    public void testMementoMultipleSaveState() {
        ImageCareTaker imageCareTaker = ImageCareTaker.getInstance();
        ImageCareTaker.getInstance().reInitialize();
        VisitorFlip visitorFlip = VisitorFlip.getInstance();


        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 3, 3, 255);
        pgmImage.setPixel(0, 0, new int[]{10}); pgmImage.setPixel(1, 0, new int[]{20}); pgmImage.setPixel(2, 0, new int[]{30});
        pgmImage.setPixel(0, 1, new int[]{40}); pgmImage.setPixel(1, 1, new int[]{50}); pgmImage.setPixel(2, 1, new int[]{60});
        pgmImage.setPixel(0, 2, new int[]{70}); pgmImage.setPixel(1, 2, new int[]{80}); pgmImage.setPixel(2, 2, new int[]{90});



        imageCareTaker.saveState(pgmImage);
        visitorFlip.visit(pgmImage);
        imageCareTaker.saveState(pgmImage);

        pgmImage.setPixel(0,0,new int[]{0});

        imageCareTaker.undo(pgmImage);

        int[][] expected = new int[3][3];
        expected[0][0]=30; expected[1][0]=20; expected[2][0]=10;
        expected[0][1]=60; expected[1][1]=50; expected[2][1]=40;
        expected[0][2]=90; expected[1][2]=80; expected[2][2]=70;

        for (int y = 0; y < pgmImage.getHeight(); y++) {
            for (int x = 0; x < pgmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pgmImage.getPixel(x, y)[0]);
            }
        }

        imageCareTaker.undo(pgmImage);



        expected[0][0]=10; expected[1][0]=20; expected[2][0]=30;
        expected[0][1]=40; expected[1][1]=50; expected[2][1]=60;
        expected[0][2]=70; expected[1][2]=80; expected[2][2]=90;

        for (int y = 0; y < pgmImage.getHeight(); y++) {
            for (int x = 0; x < pgmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pgmImage.getPixel(x, y)[0]);
            }
        }


    }

    @Test
    public void testMementoPBMImage() {
        ImageCareTaker imageCareTaker = ImageCareTaker.getInstance();
        VisitorFlip visitorFlip = VisitorFlip.getInstance();


        PBMImage pbmImage = new PBMImage(ImageType.PBM, "test.pbm", 3, 3, 1);
        pbmImage.setPixel(0, 0, new int[]{1}); pbmImage.setPixel(1, 0, new int[]{1}); pbmImage.setPixel(2, 0, new int[]{0});
        pbmImage.setPixel(0, 1, new int[]{0}); pbmImage.setPixel(1, 1, new int[]{0}); pbmImage.setPixel(2, 1, new int[]{1});
        pbmImage.setPixel(0, 2, new int[]{0}); pbmImage.setPixel(1, 2, new int[]{0}); pbmImage.setPixel(2, 2, new int[]{1});



        imageCareTaker.saveState(pbmImage);
        pbmImage.setPixel(0,0,new int[]{0});
        visitorFlip.visit(pbmImage);
        imageCareTaker.undo(pbmImage);

        int[][] expected = new int[3][3];
        expected[0][0]=1; expected[1][0]=1; expected[2][0]=0;
        expected[0][1]=0; expected[1][1]=0; expected[2][1]=1;
        expected[0][2]=0; expected[1][2]=0; expected[2][2]=1;

        for (int y = 0; y < pbmImage.getHeight(); y++) {
            for (int x = 0; x < pbmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pbmImage.getPixel(x, y)[0]);
            }
        }
    }
    @Test
    public void testMementoPGMImage() {
        ImageCareTaker imageCareTaker = ImageCareTaker.getInstance();
        VisitorFlip visitorFlip = VisitorFlip.getInstance();


        PGMImage pgmImage = new PGMImage(ImageType.PGM, "test.pgm", 3, 3, 255);
        pgmImage.setPixel(0, 0, new int[]{10}); pgmImage.setPixel(1, 0, new int[]{20}); pgmImage.setPixel(2, 0, new int[]{30});
        pgmImage.setPixel(0, 1, new int[]{40}); pgmImage.setPixel(1, 1, new int[]{50}); pgmImage.setPixel(2, 1, new int[]{60});
        pgmImage.setPixel(0, 2, new int[]{70}); pgmImage.setPixel(1, 2, new int[]{80}); pgmImage.setPixel(2, 2, new int[]{90});



        imageCareTaker.saveState(pgmImage);
        pgmImage.setPixel(0,0,new int[]{0});
        visitorFlip.visit(pgmImage);
        imageCareTaker.undo(pgmImage);

        int[][] expected = new int[3][3];
        expected[0][0]=10; expected[1][0]=20; expected[2][0]=30;
        expected[0][1]=40; expected[1][1]=50; expected[2][1]=60;
        expected[0][2]=70; expected[1][2]=80; expected[2][2]=90;

        for (int y = 0; y < pgmImage.getHeight(); y++) {
            for (int x = 0; x < pgmImage.getWidth(); x++) {
                assertEquals(expected[x][y], pgmImage.getPixel(x, y)[0]);
            }
        }
    }
    @Test
    public void testMementoPPMImage() {
        ImageCareTaker imageCareTaker = ImageCareTaker.getInstance();
        VisitorFlip visitorFlip = VisitorFlip.getInstance();


        PPMImage ppmImage = new PPMImage(ImageType.PPM, "test.ppm", 3, 3, 255);
        ppmImage.setPixel(0, 0, new int[]{255, 0, 0}); ppmImage.setPixel(1, 0, new int[]{0, 255, 0}); ppmImage.setPixel(2, 0, new int[]{0, 0, 255});
        ppmImage.setPixel(0, 1, new int[]{0, 255, 0}); ppmImage.setPixel(1, 1, new int[]{0, 0, 255}); ppmImage.setPixel(2, 1, new int[]{255, 0, 0});
        ppmImage.setPixel(0, 2, new int[]{0, 0, 255}); ppmImage.setPixel(1, 2, new int[]{255, 0, 0}); ppmImage.setPixel(2, 2, new int[]{0, 255, 0});


        imageCareTaker.saveState(ppmImage);
        ppmImage.setPixel(0,0,new int[]{0, 0, 255});
        visitorFlip.visit(ppmImage);
        imageCareTaker.undo(ppmImage);

        int[][][] expected = new int[3][3][3];
        expected[0][0]=new int[]{255, 0, 0}; expected[1][0]=new int[]{0, 255, 0}; expected[2][0]=new int[]{0, 0, 255};
        expected[0][1]=new int[]{0, 255, 0}; expected[1][1]=new int[]{0, 0, 255}; expected[2][1]=new int[]{255, 0, 0};
        expected[0][2]=new int[]{0, 0, 255}; expected[1][2]=new int[]{255, 0, 0}; expected[2][2]=new int[]{0, 255, 0};


        for (int y = 0; y < ppmImage.getHeight(); y++) {
            for (int x = 0; x < ppmImage.getWidth(); x++) {
                assertEquals(expected[x][y][0], ppmImage.getPixel(x, y)[0]);
                assertEquals(expected[x][y][1], ppmImage.getPixel(x, y)[1]);
                assertEquals(expected[x][y][2], ppmImage.getPixel(x, y)[2]);
            }
        }
    }


}
