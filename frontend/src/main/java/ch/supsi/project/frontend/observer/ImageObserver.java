package ch.supsi.project.frontend.observer;

import ch.supsi.project.backend.images.type.ImageFile;

public interface ImageObserver {
    void update(ImageFile image);
}