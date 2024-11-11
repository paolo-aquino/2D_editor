package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.Controller.*;
import ch.supsi.project.backend.images.type.ImageFile;

import java.nio.file.Path;

public class ImageEditor implements ImageEditorHandler, ImageUndoHandler{
    private static ImageEditor instance;

    private Path currentImagePath;
    private final LoadSaveControllerInterface loadSaveController;
    private final UndoControllerInterface undoController;
    private EditorStatus status;


    private ImageEditor() {
        loadSaveController = LoadSaveController.getInstance();
        undoController = UndoController.getInstance();
        status = EditorStatus.NOT_STARTED;
    }

    public static ImageEditor getInstance() {
        if(instance == null){
            instance = new ImageEditor();
        }
        return instance;
    }

    public EditorStatus getStatus() {
        return status;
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
    public void setStatusNotStarted() {
        status = EditorStatus.NOT_STARTED;
    }

    public void setStatusInProgress() {
        status = EditorStatus.IN_PROGRESS;
    }

    public void setStatusImageLoaded() {
        status = EditorStatus.IMAGE_LOADED;
    }

    @Override
    public ImageFile loadImage(Path filePath) {
        ImageFile imageFile = loadSaveController.loadImage(filePath);
        setStatusImageLoaded();
        return imageFile;
    }

    @Override
    public void saveImage(ImageFile image) {
        loadSaveController.saveImage(image,currentImagePath);
        status = EditorStatus.IMAGE_SAVED;
    }

    @Override
    public void saveImageAs(ImageFile imageFile, Path filePath) {
        loadSaveController.saveImageAs(imageFile, filePath);
        status = EditorStatus.IMAGE_SAVED;
    }

    @Override
    public void undo(ImageFile imageFile) {
        undoController.undo(imageFile);
    }
}