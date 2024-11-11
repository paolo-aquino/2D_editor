package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.command.DropDownButtonCommand;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.controller.PipelineViewController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button; // Ensure you import the JavaFX Button
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class HistoryButtonDispatcher implements DispatcherHandler {
    private final DropDownButtonCommand dropDownButtonCommand;
    private final LocalizationController localizationController;

    @FXML private Label textField; // This should be JavaFX TextField
    @FXML private Button dropdownButton; // This should be JavaFX Button

    public HistoryButtonDispatcher(PipelineViewController controller, LocalizationController localizationController) {
        this.dropDownButtonCommand = new DropDownButtonCommand(controller);
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        textField.setText(localizationController.localize("ui.pipeline.history"));
        dropdownButton.setOnAction(e -> dropDownButtonCommand.execute());
    }
}
