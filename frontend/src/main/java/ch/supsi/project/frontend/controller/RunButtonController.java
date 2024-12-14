package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;

import java.util.ArrayList;

public class RunButtonController {
    protected ImageEditor handler;

    protected RunButtonController(ImageEditor handler) {
        this.handler = handler;
    }

    public static RunButtonController create(ImageEditor handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new RunButtonController(handler);
    }

    public void runButton(Pipeline pipeline, Image image, Log log, DispatcherComponent componentInProgress, DispatcherComponent componentOnModified) {
        handler.setInProgress(true);

        for(ImageOperation operation : pipeline.getOperations()) {
            operation.execute(image.getImage());
            image.updateImage();
        }

        log.addOperations(
                new ArrayList<>() {{
                    for (ImageOperation operation : pipeline.getOperations()) {
                        add(operation.getLogName());
                    }
                }}
        );

        pipeline.clear();

        componentInProgress.setDisable(ProcessState.IN_PROGRESS);
        componentOnModified.setEnable(ProcessState.MODIFIED);
    }
}