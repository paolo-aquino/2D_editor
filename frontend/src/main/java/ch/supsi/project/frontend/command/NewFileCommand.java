package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.*;
import ch.supsi.project.frontend.model.*;

public class NewFileCommand implements Command {
    protected NewFileMediator controller;

    private Image image;
    private Pipeline pipeline;
    private Log log;
    private DispatcherComponent dispatcherComponent;

    protected NewFileCommand(NewFileMediator controller) {
        this.controller = controller;
    }

    public static NewFileCommand create(NewFileMediator controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new NewFileCommand(controller);
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void setPipeline(Pipeline pipeline) {
        this.pipeline = pipeline;
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public void setProcess(DispatcherComponent dispatcherComponent) {
        this.dispatcherComponent = dispatcherComponent;
    }

    @Override
    public void execute() {
        controller.newPage(image, pipeline, log, dispatcherComponent);
    }
}