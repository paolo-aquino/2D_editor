package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.Controller.LoadSaveController;
import ch.supsi.project.backend.Controller.LoadSaveControllerInterface;
import ch.supsi.project.backend.images.type.ImageFile;

import java.nio.file.Path;

public class ImageEditor implements ImageEditorHandler{
    private static ImageEditor instance;

    private Path currentImagePath;
    private final LoadSaveControllerInterface loadSaveController;

    private ImageEditor() {
        loadSaveController = LoadSaveController.getInstance();
    }

    public static ImageEditor getInstance() {
        if(instance == null){
            instance = new ImageEditor();
        }
        return instance;
    }

    @Override
    public Path getCurrentImagePath() {
        return currentImagePath;
    }

    @Override
    public void newPage() {

    }

    @Override
    public ImageFile loadImage(Path filePath) {
        return loadSaveController.loadImage(filePath);
    }

    @Override
    public void saveImage(ImageFile image) {
        loadSaveController.saveImage(image,currentImagePath);
    }

    @Override
    public void saveImageAs(ImageFile imageFile, Path filePath) {
        loadSaveController.saveImageAs(imageFile,filePath);
    }


}