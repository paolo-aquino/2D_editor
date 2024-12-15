package ch.supsi.project.frontend.model;

public abstract class ImageOperation implements ImageOperationHandler {
    private final String operationDescription;
    private final String logName;

    protected ImageOperation(final String operationDescription, final String logName) {
        this.operationDescription = operationDescription;
        this.logName = logName;
    }

    public String getOperationDescription() {
        return operationDescription;
    }

    public String getLogName() {
        return logName;
    }
}