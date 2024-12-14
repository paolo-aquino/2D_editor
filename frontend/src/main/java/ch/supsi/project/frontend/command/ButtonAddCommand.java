package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.ButtonAddController;
import ch.supsi.project.frontend.model.ImageOperation;

public class ButtonAddCommand implements Command {
    protected ButtonAddController controller;

    private ImageOperation imageOperation;
    private DispatcherComponent dispatcherComponent;

    protected ButtonAddCommand(ButtonAddController controller) {
        this.controller = controller;
    }

    public static ButtonAddCommand create(ButtonAddController controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new ButtonAddCommand(controller);
    }

    public void setImageOperation(ImageOperation imageOperation) {
            this.imageOperation = imageOperation;
    }

    public void setProcess(DispatcherComponent dispatcherComponent) {
        this.dispatcherComponent = dispatcherComponent;
    }

    @Override
    public void execute() {
        controller.addImageOperation(imageOperation, dispatcherComponent);
    }
}