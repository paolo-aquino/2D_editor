package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public interface ImageHandler{
    ImageFile getImage();
    void setImage(ImageFile image);
    void resetImage();
    void updateImage();
}