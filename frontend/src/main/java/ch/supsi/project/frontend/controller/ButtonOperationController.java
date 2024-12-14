package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.InstructionDTO;
import ch.supsi.project.frontend.model.InstructionHandler;


public class ButtonOperationController extends AbstractController {

    protected InstructionHandler handler;

    protected ButtonOperationController(InstructionHandler handler) {
        this.handler = handler;
    }

    public static ButtonOperationController create(InstructionHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new ButtonOperationController(handler);
    }

    public void addInstruction(InstructionDTO instruction) {
        handler.setInstruction(instruction.imagePath(), instruction.operation());
    }
}