package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.FlipOperation;
import ch.supsi.project.frontend.model.ImageEditor;

import java.util.Objects;

public class FlipButtonCommand implements MenuCommand {
    final protected ImageEditor editor;
    final protected ImageController controller;
    final protected InstructionController instructionController;
    final protected LocalizationController localizationController;
    final protected FlipOperation flipOperation;

    public FlipButtonCommand(ImageEditor editor, ImageController controller, InstructionController instructionController, LocalizationController localizationController, FlipOperation flipOperation) {
        this.editor = editor;
        this.controller = controller;
        this.instructionController = instructionController;
        this.localizationController = localizationController;
        this.flipOperation = flipOperation;
    }

    @Override
    public void execute() {
        String imagePath = Objects.requireNonNull(getClass().getResource("/assets/images/instructionBar/gioconda_flip.png")).toExternalForm();
        instructionController.setInstruction(flipOperation.getOperationDescription(), imagePath, flipOperation);
        instructionController.notifyObservers();
    }
}