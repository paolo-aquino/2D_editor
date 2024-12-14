package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface ImageEditorHandler {
    Path getCurrentImagePath();
    void setCurrentImagePath(Path currentImagePath);
    public ImageFile loadImage(Path filePath) throws IOException;
    public void saveImage(ImageFile image) throws IOException;
    public void saveImageAs(ImageFile imageFile, Path filePath) throws IOException;
    List<String> getSupportedExtensions();
}
