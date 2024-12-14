package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.SaveFileAsMediator;
import ch.supsi.project.frontend.model.Image;

public class SaveFileAsCommand implements Command {
    private final SaveFileAsMediator controller;

    private Image image;

    protected SaveFileAsCommand(SaveFileAsMediator controller) {
        this.controller = controller;
    }

    public static SaveFileAsCommand create(SaveFileAsMediator controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new SaveFileAsCommand(controller);
    }

    public void setImage(Image image) {
        this.image = image;
    }

    @Override
    public void execute() {
        controller.saveFileAs(image);
    }
}