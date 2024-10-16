package ch.supsi.project.backend.images;
//It exists a convention in file formats to identify the type of file and ensure that the data being read follows the correct format, it is the first few characters or bytes in the file.
//MagicNumber for PBM --> P1(ASCII) or P4(binary format)

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public enum FileType {
    PBM(ImageType.PBM, PBMFileStrategy.getInstance()),
    PGM(ImageType.PGM, PGMFileStrategy.getInstance()),
    PPM(ImageType.PPM, PPMFileStrategy.getInstance());

    private final ImageType imageType;
    private final FileOperationStrategy strategy;

     FileType(ImageType imageType, FileOperationStrategy strategy) {
        this.imageType = imageType;
        this.strategy = strategy;
    }

    private ImageType getImageType() {
        return imageType;
    }

    private FileOperationStrategy getStrategy() {
        return strategy;
    }

    public static ImageFile loadImage(String filePath) throws IOException {
         FileOperationStrategy imageStrategy = fromImageType(ImageType.readMagicNumber(filePath)).getStrategy();
         return imageStrategy.load(filePath);
    }

    public static void saveImage(ImageFile imageFile, String filePath) throws IOException {
         FileOperationStrategy imageStrategy = fromImageType(imageFile.getImageType()).getStrategy();
         imageStrategy.save(imageFile, filePath);
    }

    private static FileType fromImageType(ImageType imageType) {
        for (FileType fileType : FileType.values()) {
            if (fileType.getImageType().equals(imageType)) {
                return fileType;
            }
        }
        throw new IllegalArgumentException("Unsupported magic number: " + imageType.getMagicNumber());
    }
}
