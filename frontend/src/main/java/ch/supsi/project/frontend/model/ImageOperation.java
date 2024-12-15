package ch.supsi.project.frontend.model;

public abstract class ImageOperation implements ImageOperationHandler {
    private final String nameOperation;
    private final String operationDescription;
    private final String logName;

    protected ImageOperation(final String nameOperation, final String operationDescription, final String logName) {
        this.nameOperation = nameOperation;
        this.operationDescription = operationDescription;
        this.logName = logName;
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