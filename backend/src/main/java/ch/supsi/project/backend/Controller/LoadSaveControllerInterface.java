package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;

public interface LoadSaveControllerInterface extends Controller{
    ImageFile loadImage(Path filePath) throws IOException;
    void saveImage(ImageFile image, Path filePath) throws IOException;
    void saveImageAs(ImageFile imageFile, Path filePath) throws IOException;
}