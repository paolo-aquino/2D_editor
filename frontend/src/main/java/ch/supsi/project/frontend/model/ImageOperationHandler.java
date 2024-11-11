package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public interface ImageOperationHandler {
    void execute(ImageFile imageFile);
}