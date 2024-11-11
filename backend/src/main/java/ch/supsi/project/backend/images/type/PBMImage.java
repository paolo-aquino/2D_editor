package ch.supsi.project.backend.images.type;

//Monochrome Image, black and white image. It stores data in binary form where each pixel is either black(o) or white(1).

import ch.supsi.project.backend.images.edit.Visitor;
import ch.supsi.project.backend.images.persistance.Converter;

import java.awt.Color;

public class PBMImage extends ImageFile {
    private boolean[][] pixels;
    public PBMImage(ImageType imageType, String fileName, int width, int height, int maxColor) {
        super(imageType, fileName, width, height, maxColor);
        this.pixels = new boolean[width][height];
    }

    @Override
    protected Color getColorForPixel(int x, int y) {
        int[] pixelValues = this.getPixel(x, y);
        return pixelValues[0] == 1 ? Color.WHITE : Color.BLACK;
    }

    @Override
    public void setPixel(int x, int y, int[] pixelValues) {
        if (pixelValues.length != 1 || pixelValues[0] != 1 && pixelValues[0] != 0) {
            throw new IllegalArgumentException("PBM only supports values 0 or 1");
        }
        pixels[x][y] = (pixelValues[0] == 1);
    }

    @Override
    public int[] getPixel(int x, int y) {
        return new int[]{pixels[x][y] ? 1 : 0};
    }

    @Override
    public void resize(int newWidth, int newHeight) {
        this.setWidth(newWidth); this.setHeight(newHeight);
        this.pixels=new boolean[newWidth][newHeight];
    }

    @Override
    public ImageFile save() {
        PBMImage memento = new PBMImage(this.getImageType(), this.getFileName(), this.getWidth(), this.getHeight(), this.getMaxColor());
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
