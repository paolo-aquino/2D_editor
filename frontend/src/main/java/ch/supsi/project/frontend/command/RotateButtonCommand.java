package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.RotateOperation;

import java.util.Objects;

public class RotateButtonCommand implements MenuCommand{
    final ImageEditor editor;
    final ImageController controller;
    final InstructionController instructionController;

    public RotateButtonCommand(ImageEditor editor, ImageController controller, InstructionController instructionController) {
        this.editor = editor;
        this.controller = controller;
        this.instructionController = instructionController;
    }

    @Override
    public void execute() {
        String imagePath = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/gioconda_rotate.png")).toExternalForm();
        instructionController.setInstruction("Rotates the image 90 degrees to the right", imagePath, new RotateOperation());
        instructionController.notifyObservers();
    }
}
