package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.Controller.*;
import ch.supsi.project.backend.images.type.ImageFile;

import java.nio.file.Path;

public class ImageEditor implements ImageEditorHandler, ImageUndoHandler{
    private static ImageEditor instance;

    private Path currentImagePath;
    private final LoadSaveControllerInterface loadSaveController;
    private final UndoControllerInterface undoController;


    private ImageEditor() {
        loadSaveController = LoadSaveController.getInstance();
        undoController = UndoController.getInstance();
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
    public void setCurrentImagePath(Path currentImagePath) {
        this.currentImagePath = currentImagePath;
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
        loadSaveController.saveImageAs(imageFile, filePath);
    }

    @Override
    public void undo(ImageFile imageFile) {
        undoController.undo(imageFile);
    }
}