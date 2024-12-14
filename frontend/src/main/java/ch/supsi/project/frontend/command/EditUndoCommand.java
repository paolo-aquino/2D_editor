package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.controller.EditUndoController;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.Log;

public class EditUndoCommand implements Command {

    protected EditUndoController controller;

    protected Image image;
    protected Log log;
    protected DispatcherComponent component;

    protected EditUndoCommand(EditUndoController controller) {
        this.controller = controller;
    }

    public static EditUndoCommand create(EditUndoController controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new EditUndoCommand(controller);
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public void setLog(Log log) {
        this.log = log;
    }

    public void setComponent(DispatcherComponent component) {
        this.component = component;
    }

    @Override
    public void execute() {
        controller.undo(image, log, component);
    }
}