package ch.supsi.project.backend.images.edit;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;

public class VisitorFlipVertical implements Visitor{
    private static VisitorFlipVertical instance;

    private VisitorFlipVertical() {
    }
    public static VisitorFlipVertical getInstance() {
        if (instance == null) {
            instance = new VisitorFlipVertical();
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

    private void flip(ImageFile image){
        int height = image.getHeight();
        int width = image.getWidth();
        int pixleLength = image.getPixel(0,0).length;
        //invert x and y of the reciving matrix
        int [][][] tempMatrix= new int[width][height][pixleLength];

        for(int y = 0; y<height; ++y){
            for(int x = 0; x<width; ++x){
                tempMatrix[x][(height-1)-y] = image.getPixel(x, y);
            }
        }
        for(int y = 0; y<height; ++y){
            for(int x = 0; x<width; ++x){
                image.setPixel(x, y, tempMatrix[x][y]);
            }
        }
    }
}