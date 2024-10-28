package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.frontend.command.FlipButtonCommand;
import ch.supsi.project.frontend.command.NegativeButtonCommand;
import ch.supsi.project.frontend.command.RotateButtonCommand;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ButtonPaneDispatcher {
    private final FlipButtonCommand flipButtonCommand;
    private final NegativeButtonCommand negativeButtonCommand;
    private final RotateButtonCommand rotateButtonCommand;

    @FXML private Button flipButton; // Reference to the button defined in FXML
    @FXML private Button negativeButton;
    @FXML private Button rotateButton;

    public ButtonPaneDispatcher() {
        this.flipButtonCommand = new FlipButtonCommand();
        this.negativeButtonCommand = new NegativeButtonCommand();
        this.rotateButtonCommand = new RotateButtonCommand();
    }

    public void FlipDescription(ActionEvent actionEvent) {
        flipButtonCommand.execute();
    }

    public void NegativeDescription(ActionEvent actionEvent) {
        negativeButtonCommand.execute();
    }

    public void RotateDescription(ActionEvent actionEvent) {
        rotateButtonCommand.execute();
    }
}