package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.SaveAsFileMediator;
import ch.supsi.project.frontend.model.Image;

public class SaveAsFileCommand implements Command {
    protected final SaveAsFileMediator controller;

    private Image image;

    protected SaveAsFileCommand(SaveAsFileMediator controller) {
        this.controller = controller;
    }

    public static SaveAsFileCommand create(SaveAsFileMediator controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new SaveAsFileCommand(controller);
    }

    public void setImage(Image image) {
        this.image = image;
    }

    @Override
    public void execute() {
        controller.saveFileAs(image);
    }
}