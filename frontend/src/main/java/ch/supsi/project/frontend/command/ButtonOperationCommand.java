package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ButtonOperationController;
import ch.supsi.project.frontend.dto.InstructionDTO;

public class ButtonOperationCommand implements Command {

    protected ButtonOperationController controller;

    protected InstructionDTO instruction;

    protected ButtonOperationCommand(ButtonOperationController controller) {
        this.controller = controller;
    }

    public static ButtonOperationCommand create(ButtonOperationController controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new ButtonOperationCommand(controller);
    }

    public void setInstruction(InstructionDTO instruction) {
        this.instruction = instruction;
    }

    @Override
    public void execute() {
        controller.addInstruction(instruction);
    }
}