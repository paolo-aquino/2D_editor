package ch.supsi.project.backend.images.edit.Flip;

import ch.supsi.project.backend.images.ImageCommand;
import ch.supsi.project.backend.images.ImageFile;

public class Flip implements ImageCommand , FlipInterface{
    private static Flip instance;

    private Flip() {
    }
    public static Flip getInstance() {
        if (instance == null) {
            instance = new Flip();
        }
        return instance;
    }

    @Override
    public void execute(ImageFile imageFile) {
        flip(imageFile);
    }

    //flip image, mirror
    public void flip(ImageFile image){
        int width = image.getWidth();
        int height = image.getHeight();
        int pixelLength = image.getPixel(0,0).length;
        //invert x and y of the reciving matrix
        int[][][] tempMatrix = new int[width][height][pixelLength];

        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                tempMatrix[width-1-x][y] = image.getPixel(x, y);
            }
        }

        for(int y = 0; y < height; ++y){
            for(int x = 0; x < width; x++){
                image.setPixel(x, y, tempMatrix[x][y]);
            }
        }
    }
}
