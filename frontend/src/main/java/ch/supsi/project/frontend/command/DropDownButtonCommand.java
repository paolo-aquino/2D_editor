package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.PipelineViewController;

public class DropDownButtonCommand implements MenuCommand{
    private final PipelineViewController controller;

    public DropDownButtonCommand(PipelineViewController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        controller.toggleVisibility();
    }
}
