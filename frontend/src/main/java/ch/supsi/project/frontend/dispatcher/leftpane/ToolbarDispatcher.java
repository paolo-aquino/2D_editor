package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.frontend.command.FlipButtonCommand;
import ch.supsi.project.frontend.command.NegativeButtonCommand;
import ch.supsi.project.frontend.command.RotateButtonCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class ToolbarDispatcher implements DispatcherHandler {
    private final FlipButtonCommand flipButtonCommand;
    private final NegativeButtonCommand negativeButtonCommand;
    private final RotateButtonCommand rotateButtonCommand;

    @FXML private Button flipButton;
    @FXML private Button negativeButton;
    @FXML private Button rotateButton;

    public ToolbarDispatcher(final ImageEditor imageEditor, final ImageController imageController, final InstructionController instructionController) {
        this.flipButtonCommand = new FlipButtonCommand(imageEditor, imageController, instructionController);
        this.negativeButtonCommand = new NegativeButtonCommand(imageEditor, imageController, instructionController);
        this.rotateButtonCommand = new RotateButtonCommand(imageEditor, imageController, instructionController);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        flipButton.setOnAction(e -> flipButtonCommand.execute());
        negativeButton.setOnAction(e -> negativeButtonCommand.execute());
        rotateButton.setOnAction(e -> rotateButtonCommand.execute());
    }
}