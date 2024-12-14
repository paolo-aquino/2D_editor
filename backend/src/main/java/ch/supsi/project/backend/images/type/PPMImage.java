package ch.supsi.project.backend.images.type;

// Color image where each pixel contains red, green adn blue values, each color component is an integer between 0 and 255

import ch.supsi.project.backend.images.edit.Visitor;
import ch.supsi.project.backend.images.persistance.Converter;

import java.awt.*;

/**
 * @author Kevin
 */
public class PPMImage extends ImageFile{
    private int[][][] pixels;

    public PPMImage(ImageType imageType, String fileName, int width, int height, int maxColor) {
        super(imageType, fileName, width, height, maxColor);
        this.pixels = new int[width][height][3];
    }

    @Override
    protected Color getColorForPixel(int x, int y) {
        int[] pixelValues = this.getPixel(x, y);

        // Normalize each color component
        double red = (double) pixelValues[0] / this.getMaxColor();
        double green = (double) pixelValues[1] / this.getMaxColor();
        double blue = (double) pixelValues[2] / this.getMaxColor();

        // Clamp the values between 0 and 1
        red = Math.min(1.0, Math.max(0.0, red));
        green = Math.min(1.0, Math.max(0.0, green));
        blue = Math.min(1.0, Math.max(0.0, blue));

        // Convert normalized values back to the 0-255 range (int)
        int r = (int) (red * 255);
        int g = (int) (green * 255);
        int b = (int) (blue * 255);

        // Return the color with the correct int values
        return new Color(r, g, b);
    }

    @Override
    public void setPixel(int x, int y, int[] pixelValues) {
        if (pixelValues.length != 3 ||
            pixelValues[0] < 0 || pixelValues[0] > 255 ||
            pixelValues[1] < 0 || pixelValues[1] > 255 ||
            pixelValues[2] < 0 || pixelValues[2] > 255)
            throw new IllegalArgumentException("RGB values must be between 0 and 255");

        pixels[x][y][0] = pixelValues[0]; // --> Red
        pixels[x][y][1] = pixelValues[1]; // --> Green
        pixels[x][y][2] = pixelValues[2]; // --> Blue
    }

    @Override
    public int[] getPixel(int x, int y) {
        return new int[]{pixels[x][y][0], pixels[x][y][1], pixels[x][y][2]}; // --> Returning RGB values in order [Red, Green, Blue]
    }
    @Override
    public void resize(int newWidth, int newHeight) {
        this.setWidth(newWidth); this.setHeight(newHeight);
        this.pixels=new int[newWidth][newHeight][3];
    }
    @Override
    public ImageFile save() {
        PPMImage memento = new PPMImage(this.getImageType(), this.getFileName(), this.getWidth(), this.getHeight(), this.getMaxColor());
        memento.restore(this);
        return memento;
    }

    @Override
    public <T extends ImageFile> T accept(Converter<T> converter) {
        return converter.convert(this);
    }

    @Override
    public void accept(Visitor visitor) {visitor.visit(this);}
}
