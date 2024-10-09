package ch.supsi.project.backend.images;

public class ImageFactory {
    public static ImageFile createImage(FileType fileType, int width, int height, String fileName) {
        switch (fileType) {
            case PBM -> {
                return new PBMImage(fileName, width, height);
            }
            case PGM -> {
                return new PGMImage(fileName, width, height);
            }
            case PPM -> {
                return new PPMImage(fileName, width, height);
            }
            default -> {throw new IllegalArgumentException("Unsupported file type: " + fileType);}
        }
    }
}
