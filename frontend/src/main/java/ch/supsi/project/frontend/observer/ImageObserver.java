package ch.supsi.project.frontend.observer;

import ch.supsi.project.backend.images.type.ImageFile;
import javafx.scene.image.WritableImage;

public interface ImageObserver {
    void update(WritableImage image);
}
