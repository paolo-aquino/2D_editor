package ch.supsi.project.backend.images.type;

import ch.supsi.project.backend.images.edit.Visitor;
import ch.supsi.project.backend.images.memento.MementoImageFile;
import ch.supsi.project.backend.images.persistance.Converter;

public abstract class ImageFile implements MementoImageFile {

    //region Fields

    //region Private
    private final ImageType imageType;
    private String fileName;
    private int width;
    private int height;
    //endregion
    //endregion

    //region Constructors
    public ImageFile(ImageType imageType, String fileName, int width, int height) {
        this.imageType = imageType;
        this.fileName = fileName;
        this.width = width;
        this.height = height;
    }
    //endregion

    //region Methods

    //region Public

    public ImageType getImageType() {
        return imageType;
    }

    public String getFileName() {
        return fileName;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    //Methods for pixel manipulation
    public abstract void setPixel(int x, int y, int[] pixelValues);
    public abstract int[] getPixel(int x, int y);
    public abstract void resize(int newWidth, int newHeight);

    public void restore(ImageFile memento){
        this.setWidth(memento.getWidth());
        this.setHeight(memento.getHeight());
        this.resize(memento.getWidth(),memento.getHeight());

        for(int y=0; y<this.getHeight(); ++y){
            for(int x=0; x<this.getWidth(); ++x){
                this.setPixel(x,y,memento.getPixel(x,y));
            }
        }
    }
    public abstract ImageFile save();

    public abstract <T extends ImageFile> T accept(Converter<T> converter);

    public abstract void accept(Visitor visitor);

    //endregion
    //endregion
}
