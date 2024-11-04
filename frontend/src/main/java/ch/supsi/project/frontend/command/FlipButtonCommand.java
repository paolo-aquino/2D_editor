package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.model.FlipOperation;
import ch.supsi.project.frontend.model.ImageEditor;

import java.util.Objects;

public class FlipButtonCommand implements MenuCommand {
    final ImageEditor editor;
    final ImageController controller;
    final InstructionController instructionController;

    public FlipButtonCommand(ImageEditor editor, ImageController controller, InstructionController instructionController) {
        this.editor = editor;
        this.controller = controller;
        this.instructionController = instructionController;
    }

    @Override
    public void execute() {
        String imagePath = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/gioconda_flip.png")).toExternalForm();
        instructionController.setInstruction("Flips the image left-to-right", imagePath, new FlipOperation());
        instructionController.notifyObservers();
    }
}