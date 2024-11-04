package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.Controller.EditController;
import ch.supsi.project.backend.Controller.EditControllerInterface;

public abstract class ImageOperation implements ImageOperationHandler{
    private final String nameOperation;
    private final EditControllerInterface editController;

    protected ImageOperation(final String nameOperation) {
        this.nameOperation = nameOperation;
        this.editController = EditController.getInstance();
    }

    public EditControllerInterface getEditController() {
        return editController;
    }

    @Override
    public String toString() {
        return nameOperation;
    }
}