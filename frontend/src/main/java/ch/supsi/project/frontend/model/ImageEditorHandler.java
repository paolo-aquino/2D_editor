package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;

public interface ImageEditorHandler {
    Path getCurrentImagePath();
    void setCurrentImagePath(Path currentImagePath);
    void newPage();
    public ImageFile loadImage(Path filePath);
    public void saveImage(ImageFile image);
    public void saveImageAs(ImageFile imageFile, Path filePath);
}
