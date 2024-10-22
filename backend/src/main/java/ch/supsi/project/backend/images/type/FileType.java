package ch.supsi.project.backend.images.type;
//It exists a convention in file formats to identify the type of file and ensure that the data being read follows the correct format, it is the first few characters or bytes in the file.
//MagicNumber for PBM --> P1(ASCII) or P4(binary format)

import ch.supsi.project.backend.images.persistance.FileOperationStrategy;
import ch.supsi.project.backend.images.persistance.PBMFileStrategy;
import ch.supsi.project.backend.images.persistance.PGMFileStrategy;
import ch.supsi.project.backend.images.persistance.PPMFileStrategy;

import java.io.IOException;

public enum FileType {
    PBM(ImageType.PBM, PBMFileStrategy.getInstance(), ".pbm"),
    PGM(ImageType.PGM, PGMFileStrategy.getInstance(), ".pgm"),
    PPM(ImageType.PPM, PPMFileStrategy.getInstance(), ".ppm");

    private final ImageType imageType;
    private final FileOperationStrategy strategy;
    private final String extension;

     FileType(ImageType imageType, FileOperationStrategy strategy, String extension) {
        this.imageType = imageType;
        this.strategy = strategy;
        this.extension = extension;
    }

    private ImageType getImageType() {
        return imageType;
    }

    private FileOperationStrategy getStrategy() {
        return strategy;
    }

    private String getExtension() {
         return extension;
    }

    public static ImageFile loadImage(String filePath) throws IOException {
         FileOperationStrategy imageStrategy = fromImageType(ImageType.readMagicNumber(filePath)).getStrategy();
         return imageStrategy.load(filePath);
    }

    public static void saveImage(ImageFile imageFile, String filePath) throws IOException {
         FileOperationStrategy imageStrategy = fromImageType(imageFile.getImageType()).getStrategy();
         imageStrategy.save(imageFile, filePath);
    }

    public static void saveAs(ImageFile imageFile, String filePath) throws IOException {
         FileOperationStrategy imageStrategy = fromImageType(imageFile.getImageType()).getStrategy();
         imageStrategy.save(imageFile, filePath);
    }

    private static FileType getFromFilePath(String filePath) {
         for (FileType fileType : FileType.values()) {
             if (filePath.endsWith(fileType.getExtension())) {
                 return fileType;
             }
         }
         throw new IllegalArgumentException("Unsupported file type: " + filePath);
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
