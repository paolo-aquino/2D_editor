package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.persistance.FileSystemManager;
import ch.supsi.project.backend.images.persistance.FileSystemManagerInterface;
import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;

public class LoadSaveInvoker extends Controller implements LoadSaveControllerInterface {
    private static LoadSaveInvoker instance;

    private static FileSystemManagerInterface fileSystemManagerInterface;

    private LoadSaveInvoker() {
        fileSystemManagerInterface = FileSystemManager.getInstance();
    }

    public static LoadSaveInvoker getInstance() {
        if (instance == null) {
            instance = new LoadSaveInvoker();
        }
        return instance;
    }

    public ImageFile loadImage(Path filePath) {
        try {
            return fileSystemManagerInterface.loadImage(filePath.toAbsolutePath().toString());
        }  catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void saveImage(ImageFile image, Path filePath) {
        try {
            fileSystemManagerInterface.saveImage(image, filePath.toAbsolutePath().toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveImageAs(ImageFile imageFile, Path filePath) {
        try {
            fileSystemManagerInterface.saveImageAs(imageFile, filePath.toAbsolutePath().toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}