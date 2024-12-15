package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.DropDrownButtonController;

public class DropDownButtonCommand implements Command {
    protected final DropDrownButtonController controller;

    protected DropDownButtonCommand(DropDrownButtonController controller) {
        this.controller = controller;
    }

    public static DropDownButtonCommand create(DropDrownButtonController controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new DropDownButtonCommand(controller);
    }

    @Override
    public void execute() {
        controller.toggleVisibility();
    }
}