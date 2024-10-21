package ch.supsi.project.backend.images.edit.rotate;

import ch.supsi.project.backend.images.ImageCommand;
import ch.supsi.project.backend.images.ImageFile;

public class Rotate implements ImageCommand, RotateInterface {
    private static Rotate instance;

    private Rotate() {
    }
    public static Rotate getInstance() {
        if (instance == null) {
            instance = new Rotate();
        }
        return instance;
    }

    @Override
    public void execute(ImageFile imageFile) {
        rotate(imageFile);
    }

    //90 degree rotation
    public void rotate(ImageFile image){
        int newWidth = image.getHeight();
        int newHeight = image.getWidth();
        int pixelLength = image.getPixel(0,0).length;
        //invert x and y of the reciving matrix
        int[][][] tempMatrix = new int[newWidth][newHeight][pixelLength];

        for (int y = 0; y < image.getHeight(); ++y) {
            for (int x = 0; x < image.getWidth(); ++x) {
                tempMatrix[newWidth-1-y][ x] = image.getPixel(x, y);
            }
        }
        //if(newWidth != newHeight) image.resizePixlesGrid(newWidth, newHeight);
        for(int y = 0; y < newHeight; ++y){
            for(int x = 0; x < newWidth; x++){
                image.setPixel(x, y, tempMatrix[x][y]);
            }
        }
    }
    /*
    @Override
    public void resizePixlesGrid(int newWidth, int newHeight) {
        int depth = this.getPixel(0,0).length;
        int[][][] newPixleGrid = new int[newWidth][newHeight][depth];


        int oldHeight = this.getHeight();
        int oldWidth = this.getWidth();

        int minHeight = Math.min(oldHeight, newHeight);
        int minWidth = Math.min(oldWidth, newWidth);
        //update pixle grid
        //for (int y = 0; y < minHeight; y++) {
        //    for (int x = 0; x < minWidth; x++) {
        //        // Copia i tre valori di colore (RGB) per ogni pixel
        //      for (int z = 0; z < depth; z++) {
        //            newPixleGrid[x][y][z] = this.pixels[x][y][z];
        //        }
        //    }
       // }

        //update image data
        this.setHeight(newHeight);
        this.setWidth(newWidth);
        this.pixels = newPixleGrid;
    }

     */
}
