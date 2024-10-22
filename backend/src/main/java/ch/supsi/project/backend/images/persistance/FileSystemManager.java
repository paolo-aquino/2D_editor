package ch.supsi.project.backend.images.persistance;


import ch.supsi.project.backend.images.type.FileType;
import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;

public class FileSystemManager {

    private static FileSystemManager instance;


    public static FileSystemManager getInstance() {
        if (instance == null) {
            instance = new FileSystemManager();
        }
        return instance;
    }

    public ImageFile loadImage(String filePath) throws IOException {
        return FileType.loadImage(filePath);
    }

    public void saveImage(ImageFile image, String filePath) throws IOException {
        FileType.saveImage(image, filePath);
    }

    public void saveImageAs(ImageFile image, String filePath) throws IOException {
        FileType.saveAs(image, filePath);
    }
}
