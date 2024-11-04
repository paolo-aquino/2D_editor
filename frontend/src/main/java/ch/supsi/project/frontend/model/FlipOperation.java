package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public class FlipOperation extends ImageOperation {

    public FlipOperation() {
        super("Flip image");
    }

    @Override
    public void execute(ImageFile imageFile) {
        getEditController().flip(imageFile);
    }
}