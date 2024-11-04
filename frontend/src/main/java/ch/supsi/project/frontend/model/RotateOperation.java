package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public class RotateOperation extends ImageOperation{
    public RotateOperation() {
        super("Rotate image");
    }

    @Override
    public void execute(ImageFile imageFile) {
        getEditController().rotate(imageFile);
    }
}
