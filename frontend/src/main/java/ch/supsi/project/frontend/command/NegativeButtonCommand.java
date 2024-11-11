package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.NegativeOperation;

import java.util.Objects;

public class NegativeButtonCommand implements MenuCommand{
    final private ImageEditor editor;
    final private ImageController controller;
    final private InstructionController instructionController;
    final private NegativeOperation negativeOperation;

    public NegativeButtonCommand(ImageEditor editor, ImageController controller, InstructionController instructionController, NegativeOperation negativeOperation) {
        this.editor = editor;
        this.controller = controller;
        this.instructionController = instructionController;
        this.negativeOperation = negativeOperation;
    }
    @Override
    public void execute() {
        String imagePath = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/gioconda_negative.png")).toExternalForm();
        instructionController.setInstruction(negativeOperation.getOperationDescription(), imagePath, negativeOperation);
        instructionController.notifyObservers();
    }
}
