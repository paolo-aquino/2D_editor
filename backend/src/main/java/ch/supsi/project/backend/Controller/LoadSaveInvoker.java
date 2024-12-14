package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.persistance.FileSystemManager;
import ch.supsi.project.backend.images.persistance.PersistanceManagerInterface;
import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;

public class LoadSaveInvoker implements LoadSaveControllerInterface {
    private static LoadSaveInvoker instance;

    private static PersistanceManagerInterface persistanceManagerInterface;

    private LoadSaveInvoker() {
        persistanceManagerInterface = FileSystemManager.getInstance();
    }

    public static LoadSaveInvoker getInstance() {
        if (instance == null) {
            instance = new LoadSaveInvoker();
        }
        return instance;
    }

    public ImageFile loadImage(Path filePath) throws IOException {
        return persistanceManagerInterface.loadImage(filePath.toAbsolutePath().toString());
    }

    public void saveImage(ImageFile image, Path filePath) throws IOException {
        persistanceManagerInterface.saveImage(image, filePath.toAbsolutePath().toString());
    }

    public void saveImageAs(ImageFile imageFile, Path filePath) throws IOException {
        persistanceManagerInterface.saveImageAs(imageFile, filePath.toAbsolutePath().toString());
    }
}