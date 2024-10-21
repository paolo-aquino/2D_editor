package ch.supsi.project.backend.images.edit;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;

public class VisitorRotate implements Visitor{
    private static VisitorRotate instance;

    private VisitorRotate() {
    }
    public static VisitorRotate getInstance() {
        if (instance == null) {
            instance = new VisitorRotate();
        }
        return instance;
    }
    @Override
    public void visit(PBMImage image){
        rotate(image);
    }
    @Override
    public void visit(PGMImage image){
        rotate(image);
    }
    @Override
    public void visit(PPMImage image){
        rotate(image);
    }


    //90 degree rotation
    private void rotate(ImageFile image){
        int height = image.getHeight();
        int width = image.getWidth();
        int pixleLength = image.getPixel(0,0).length;
        //invert x and y of the reciving matrix
        int [][][] tempMatrix= new int[height][width][pixleLength];

        for(int y = 0; y<height; ++y){
            for(int x = 0; x<width; ++x){
                //anticlock wise
                //tempMatrix[y][(width-1) - x] = image.getPixel(x, y);
                //clock wise
                tempMatrix[(height-1)-y][ x] = image.getPixel(x, y);
            }
        }
        int newWidth = height;
        int newHeight = width;
        image.resize(newWidth, newHeight);
        for(int y = 0; y<newHeight; ++y){
            for(int x = 0; x<newWidth; ++x){
                image.setPixel(x, y, tempMatrix[x][y]);
            }
        }
    }
}
