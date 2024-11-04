package ch.supsi.project.frontend.observer;

import ch.supsi.project.frontend.model.ImageOperation;
import javafx.scene.image.WritableImage;

public interface InstructionObserver {
    void update(String description, String imagePath, ImageOperation operation);
}
