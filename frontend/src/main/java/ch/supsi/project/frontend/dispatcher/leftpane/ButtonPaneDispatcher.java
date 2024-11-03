package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.backend.Controller.EditController;
import ch.supsi.project.frontend.command.FlipButtonCommand;
import ch.supsi.project.frontend.command.NegativeButtonCommand;
import ch.supsi.project.frontend.command.RotateButtonCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class ButtonPaneDispatcher implements DispatcherHandler {
    private final FlipButtonCommand flipButtonCommand;
    private final NegativeButtonCommand negativeButtonCommand;
    private final RotateButtonCommand rotateButtonCommand;

    @FXML private Button flipButton;
    @FXML private Button negativeButton;
    @FXML private Button rotateButton;

    public ButtonPaneDispatcher(final ImageEditor imageEditor, final ImageController imageController) {
        this.flipButtonCommand = new FlipButtonCommand(imageEditor, imageController);
        this.negativeButtonCommand = new NegativeButtonCommand(imageEditor, imageController);
        this.rotateButtonCommand = new RotateButtonCommand(imageEditor, imageController);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        flipButton.setOnAction(e -> flipButtonCommand.execute());
        negativeButton.setOnAction(e -> negativeButtonCommand.execute());
        rotateButton.setOnAction(e -> rotateButtonCommand.execute());
    }
}