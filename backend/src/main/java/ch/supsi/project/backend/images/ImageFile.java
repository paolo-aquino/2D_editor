package ch.supsi.project.backend.images;

public abstract class ImageFile {
    //region Fields

    //region Private
    private String magicNumber;
    private String fileName;
    private int width;
    private int height;
    //endregion
    //endregion

    //region Constructors
    public ImageFile(String magicNumber, String fileName, int width, int height) {
        this.magicNumber = magicNumber;
        this.fileName = fileName;
        this.width = width;
        this.height = height;
    }
    //endregion

    //region Methods

    //region Public

    public String getMagicNumber() {
        return magicNumber;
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

    public void setMagicNumber(String magicNumber) {
        this.magicNumber = magicNumber;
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

    //endregion
    //endregion
}
