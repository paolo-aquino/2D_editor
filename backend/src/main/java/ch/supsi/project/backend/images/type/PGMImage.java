package ch.supsi.project.backend.images.type;

//Grayscale image where each pixel can take a value between 0 and 255

import ch.supsi.project.backend.images.edit.Visitor;
import ch.supsi.project.backend.images.persistance.Converter;

import java.awt.*;

public class PGMImage extends ImageFile {
    private int[][] pixels;
    public PGMImage(ImageType imageType, String fileName, int width, int height, int maxColor) {
        super(imageType, fileName, width, height, maxColor);
        pixels = new int[width][height];
    }

    @Override
    protected Color getColorForPixel(int x, int y) {
        int[] pixelValues = this.getPixel(x, y);
        double grayValue = (double) pixelValues[0] / this.getMaxColor();
        grayValue = Math.min(1.0, Math.max(0.0, grayValue));  // Clamp value

        // Convert to 0-255 range and cast to int
        int intGrayValue = (int) (grayValue * 255);

        return new Color(intGrayValue, intGrayValue, intGrayValue);  // RGB values as integers in range [0, 255]
    }


    @Override
    public void setPixel(int x, int y, int[] pixelValues) {
        if (pixelValues.length != 1 || pixelValues[0] < 0 || pixelValues[0] > 255)
            throw new IllegalArgumentException("PGM supports values between 0 and 255");
        pixels[x][y] = pixelValues[0];
    }

    @Override
    public int[] getPixel(int x, int y) {
        return new int[]{pixels[x][y]};
    }
    @Override
    public void resize(int newWidth, int newHeight) {
        this.setWidth(newWidth); this.setHeight(newHeight);
        this.pixels=new int[newWidth][newHeight];
    }
    @Override
    public ImageFile save() {
        PGMImage memento = new PGMImage(this.getImageType(), this.getFileName(), this.getWidth(), this.getHeight(), this.getMaxColor());
        memento.restore(this);
        return memento;
    }


    @Override
    public <T extends ImageFile> T accept(Converter<T> converter) {
        return converter.convert(this);
    }
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
