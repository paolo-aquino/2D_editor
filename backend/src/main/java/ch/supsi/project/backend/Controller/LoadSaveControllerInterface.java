package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.persistance.FileSystemManagerInterface;
import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;

public interface LoadSaveControllerInterface {
    ImageFile loadImage(Path filePath);
    void saveImage(ImageFile image, Path filePath);
    void saveImageAs(ImageFile imageFile, Path filePath);
}
