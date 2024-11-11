package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.RotateLeftOperation;
import ch.supsi.project.frontend.model.RotateOperation;

import java.util.Objects;

public class RotateButtonCommand implements MenuCommand{
    final private ImageEditor editor;
    final private ImageController controller;
    final private InstructionController instructionController;
    final private LocalizationController localizationController;
    final private RotateOperation rotateOperation;

    public RotateButtonCommand(ImageEditor editor, ImageController controller, InstructionController instructionController, LocalizationController localizationController, RotateOperation rotateOperation) {
        this.editor = editor;
        this.controller = controller;
        this.instructionController = instructionController;
        this.localizationController = localizationController;
        this.rotateOperation = rotateOperation;
    }

    @Override
    public void execute() {
        String imagePath = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/gioconda_rotate.png")).toExternalForm();
        instructionController.setInstruction(rotateOperation.getOperationDescription(), imagePath, rotateOperation);
        instructionController.notifyObservers();
    }
}