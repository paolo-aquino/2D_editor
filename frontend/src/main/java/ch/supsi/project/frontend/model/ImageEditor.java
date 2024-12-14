package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.Controller.*;
import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class ImageEditor implements ImageEditorHandler, EditHandler, UndoHandler {
    private static ImageEditor instance;
    private Path currentImagePath;
    private boolean isInProgress;

    private final EditControllerInterface editController;
    private final LoadSaveControllerInterface loadSaveController;
    private final UndoControllerInterface undoController;
    private final SupportedExtensionController supportedExtensionController;

    private ImageEditor() {
        isInProgress = false;

        editController = EditController.getInstance();
        loadSaveController = LoadSaveController.getInstance();
        undoController = UndoController.getInstance();
        supportedExtensionController = SupportedExtensionController.getInstance();
    }

    public static ImageEditor getInstance() {
        if(instance == null){
            instance = new ImageEditor();
        }
        return instance;
    }

    public boolean isInProgress() {
        return isInProgress;
    }

    public void setInProgress(boolean isInProgress) {
        this.isInProgress = isInProgress;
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
    public ImageFile loadImage(Path filePath) throws IOException {
        return loadSaveController.loadImage(filePath);
    }

    @Override
    public void saveImage(ImageFile image) throws IOException {
        loadSaveController.saveImage(image,currentImagePath);
    }

    @Override
    public void saveImageAs(ImageFile imageFile, Path filePath) throws IOException {
        loadSaveController.saveImageAs(imageFile, filePath);
    }

    @Override
    public void flipVertical(ImageFile imageFile){
        editController.flipVertical(imageFile);
    }

    @Override
    public void flipHorizontal(ImageFile imageFile){
        editController.flipHorizontal(imageFile);
    }

    @Override
    public void rotateRight(ImageFile imageFile){
        editController.rotateRight(imageFile);
    }

    @Override
    public void rotateLeft(ImageFile imageFile){
        editController.rotateLeft(imageFile);
    }

    @Override
    public void negative(ImageFile imageFile){
        editController.negative(imageFile);
    }

    @Override
    public void undo(ImageFile imageFile) {
        undoController.undo(imageFile);
    }

    @Override
    public List<String> getSupportedExtensions() {
        return supportedExtensionController.getSupportedExtensions();
    }
}