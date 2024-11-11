package ch.supsi.project.frontend.model;

public abstract class RotateOperation extends ImageOperation{
    protected RotateOperation(final String nameOperation, final String operationDescription, final String logName) {
        super(nameOperation, operationDescription, logName);
    }
}