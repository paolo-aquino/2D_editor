package ch.supsi.project.frontend.command;


import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.SaveFileController;
import ch.supsi.project.frontend.model.Image;

public class SaveFileCommand implements Command {
    private final SaveFileController controller;

    private Image image;
    private DispatcherComponent component;

    protected SaveFileCommand(SaveFileController controller) {
        this.controller = controller;
    }

    public static SaveFileCommand create(SaveFileController controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new SaveFileCommand(controller);
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void setComponent(DispatcherComponent component) {
        this.component = component;
    }

    @Override
    public void execute() {
        controller.saveFile(image, component);
    }
}