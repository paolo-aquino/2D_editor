package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.Controller.EditController;
import ch.supsi.project.backend.Controller.EditControllerInterface;

public abstract class ImageOperation implements ImageOperationHandler {
    private final String nameOperation;
    private final String operationDescription;
    private final String logName;
    private final EditControllerInterface editController;

    protected ImageOperation(final String nameOperation, final String operationDescription, final String logName) {
        this.nameOperation = nameOperation;
        this.operationDescription = operationDescription;
        this.logName = logName;
        this.editController = EditController.getInstance();
    }

    public EditControllerInterface getEditController() {
        return editController;
    }

    public String getNameOperation() {
        return nameOperation;
    }

    public String getOperationDescription() {
        return operationDescription;
    }

    public String getLogName() {
        return logName;
    }

    @Override
    public String toString() {
        return nameOperation;
    }
}