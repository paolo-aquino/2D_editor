package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public interface ImageOperationHandler {
//    void flip(ImageFile imageFile);
//    void negative(ImageFile imageFile);
//    void rotate(ImageFile imageFile);

    void execute(ImageFile imageFile);
}
