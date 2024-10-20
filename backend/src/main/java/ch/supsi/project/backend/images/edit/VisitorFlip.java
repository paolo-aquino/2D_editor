package ch.supsi.project.backend.images.edit;

import ch.supsi.project.backend.images.ImageFile;
import ch.supsi.project.backend.images.PBMImage;
import ch.supsi.project.backend.images.PGMImage;
import ch.supsi.project.backend.images.PPMImage;

public class VisitorFlip implements Visitor{
    private static VisitorFlip instance;

    private VisitorFlip() {
    }
    public static VisitorFlip getInstance() {
        if (instance == null) {
            instance = new VisitorFlip();
        }
        return instance;
    }
    @Override
    public void visit(PBMImage pbmImage) {
        flip(pbmImage);
    }

    @Override
    public void visit(PGMImage pgmImage) {
        flip(pgmImage);
    }

    @Override
    public void visit(PPMImage ppmImage) {
        flip(ppmImage);
    }

    //flip image, mirrorw
    private void flip(ImageFile image){
        int height = image.getHeight();
        int width = image.getWidth();
        int pixleLength = image.getPixel(0,0).length;
        //invert x and y of the reciving matrix
        int [][][] tempMatrix= new int[height][width][pixleLength];

        for(int y = 0; y<height; ++y){
            for(int x = 0; x<width; ++x){
                tempMatrix[(width-1)-x][y] = image.getPixel(x, y);
            }
        }
        for(int y = 0; y<width; ++y){
            for(int x = 0; x<height; ++x){
                image.setPixel(x, y, tempMatrix[x][y]);
            }
        }
    }
}
