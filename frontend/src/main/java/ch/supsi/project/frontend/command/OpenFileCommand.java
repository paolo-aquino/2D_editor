package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.OpenFileMediator;
import ch.supsi.project.frontend.model.Image;

public class OpenFileCommand implements Command {
    protected OpenFileMediator controller;

    private Image image;
    private DispatcherComponent dispatcherComponent;

    protected OpenFileCommand(OpenFileMediator controller) {
        this.controller = controller;
    }

    public static OpenFileCommand create(OpenFileMediator controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new OpenFileCommand(controller);
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void setProcess(DispatcherComponent dispatcherComponent) {
        this.dispatcherComponent = dispatcherComponent;
    }

    @Override
    public void execute() {
        controller.openFile(image, dispatcherComponent);
    }
}