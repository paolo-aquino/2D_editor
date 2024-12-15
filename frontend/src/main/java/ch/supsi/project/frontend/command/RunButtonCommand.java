package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.RunButtonController;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.Log;
import ch.supsi.project.frontend.model.Pipeline;

public class RunButtonCommand implements Command {
    protected final RunButtonController controller;

    private Pipeline pipeline;
    private Image image;
    private Log log;
    private DispatcherComponent componentOnProgress;
    private DispatcherComponent componentOnModified;

    protected RunButtonCommand(RunButtonController controller) {
        this.controller = controller;
    }

    public static RunButtonCommand create(RunButtonController controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new RunButtonCommand(controller);
    }

    public void setPipeline(Pipeline pipeline) {
        this.pipeline = pipeline;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void setComponentOnProgress(DispatcherComponent componentOnProgress) {
        this.componentOnProgress = componentOnProgress;
    }

    public void setComponentOnModified(DispatcherComponent componentOnModified) {
        this.componentOnModified = componentOnModified;
    }

    public void setLog(Log log) {
        this.log = log;
    }

    @Override
    public void execute() {
        controller.runButton(pipeline, image, log, componentOnProgress, componentOnModified);
    }
}