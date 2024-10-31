package ch.supsi.project.backend.images.persistance;


import ch.supsi.project.backend.images.type.FileType;
import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.ImageType;

import java.io.IOException;

public class FileSystemManager implements FileSystemManagerInterface{

    private static FileSystemManager instance;


    public static FileSystemManager getInstance() {
        if (instance == null) {
            instance = new FileSystemManager();
        }
        return instance;
    }

    public ImageFile loadImage(String filePath) throws IOException {
        FileOperationStrategy imageStrategy = FileType.fromImageType(ImageType.readMagicNumber(filePath)).getStrategy();
        return imageStrategy.load(filePath);
    }

    public void saveImage(ImageFile image, String filePath) throws IOException {
        FileOperationStrategy imageStrategy = FileType.fromImageType(image.getImageType()).getStrategy();
        imageStrategy.save(image, filePath);
    }

    public void saveImageAs(ImageFile imageFile, String filePath) throws IOException {
        FileOperationStrategy imageStrategy = FileType.getFromFilePath(filePath).getStrategy();
        ImageFile image = imageStrategy.convert(imageFile, filePath);
        saveImage(image, filePath);
    }
}
