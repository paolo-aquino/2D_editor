package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public class RotateLeftOperation extends RotateOperation{
    public RotateLeftOperation(final String nameOperation, final String operationDescription, final String logName) {
        super(nameOperation, operationDescription, logName);
    }

    @Override
    public void execute(ImageFile imageFile) {
        getEditController().rotateLeft(imageFile);
    }
}
