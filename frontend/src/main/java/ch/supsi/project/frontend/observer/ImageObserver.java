package ch.supsi.project.frontend.observer;


import ch.supsi.project.backend.images.type.ImageFile;

public interface ImageObserver extends Observer<ImageFile> {
    @Override
    void update(ImageFile image);
}