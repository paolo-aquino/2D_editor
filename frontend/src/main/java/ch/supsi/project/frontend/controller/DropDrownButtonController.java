package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.PipelineHandler;

public class DropDrownButtonController extends AbstractController {
    protected final PipelineHandler handler;

    protected DropDrownButtonController(PipelineHandler handler) {
        this.handler = handler;
    }

    public static DropDrownButtonController create(PipelineHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new DropDrownButtonController(handler);
    }

    public void toggleVisibility() {
        handler.toggleVisibility();
    }
}