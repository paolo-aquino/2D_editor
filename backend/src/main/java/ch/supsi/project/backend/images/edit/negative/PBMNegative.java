package ch.supsi.project.backend.images.edit.negative;

import ch.supsi.project.backend.images.ImageCommand;
import ch.supsi.project.backend.images.ImageFile;

public class PBMNegative implements ImageCommand, NegativeInterface{
    private static PBMNegative instance;

    private PBMNegative() {
    }
    public static PBMNegative getInstance() {
        if (instance == null) {
            instance = new PBMNegative();
        }
        return instance;
    }

    @Override
    public void execute(ImageFile imageFile) {
        negative(imageFile);
    }

    //flip image, mirror
    public void negative(ImageFile image){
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
