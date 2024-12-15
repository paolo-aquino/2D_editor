package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.dto.PipelineDTO;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.model.PipelineHandler;
import ch.supsi.project.frontend.model.ProcessState;

public class ButtonAddController extends AbstractController {
    protected final PipelineHandler handler;

    protected ButtonAddController(PipelineHandler handler) {
        this.handler = handler;
    }

    public static ButtonAddController create(PipelineHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new ButtonAddController(handler);
    }

    public void addImageOperation(ImageOperation imageOperation, DispatcherComponent dispatcherComponent) {
        handler.setPipeline(new PipelineDTO(imageOperation, true));

        if(!handler.getOperations().isEmpty())
            dispatcherComponent.setEnable(ProcessState.IN_PROGRESS);
    }
}