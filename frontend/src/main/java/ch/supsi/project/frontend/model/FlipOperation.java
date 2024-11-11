package ch.supsi.project.frontend.model;

public abstract class FlipOperation extends ImageOperation{
    protected FlipOperation(String nameOperation, String operationDescription, String logName) {
        super(nameOperation, operationDescription, logName);
    }
}