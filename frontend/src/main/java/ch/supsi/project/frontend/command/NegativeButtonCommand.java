package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.NegativeOperation;

import java.util.Objects;

public class NegativeButtonCommand implements MenuCommand{
    final ImageEditor editor;
    final ImageController controller;
    final InstructionController instructionController;

    public NegativeButtonCommand(ImageEditor editor, ImageController controller, InstructionController instructionController) {
        this.editor = editor;
        this.controller = controller;
        this.instructionController = instructionController;
    }
    @Override
    public void execute() {
        String imagePath = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/gioconda_negative.png")).toExternalForm();
        instructionController.setInstruction("Inverts colors, making light areas dark and dark areas light", imagePath, new NegativeOperation());
        instructionController.notifyObservers();
    }
}
