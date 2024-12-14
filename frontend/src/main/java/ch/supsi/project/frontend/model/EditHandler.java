package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public interface EditHandler {
    void flipVertical(ImageFile imageFile);
    void flipHorizontal(ImageFile imageFile);
    void rotateRight(ImageFile imageFile);
    void rotateLeft(ImageFile imageFile);
    void negative(ImageFile imageFile);
}