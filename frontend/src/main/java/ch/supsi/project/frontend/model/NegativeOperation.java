package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public class NegativeOperation extends ImageOperation{
    public NegativeOperation() {
        super("Negative Image");
    }

    @Override
    public void execute(ImageFile imageFile) {
        getEditController().negative(imageFile);
    }
}
