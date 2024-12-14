package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.command.DropDownButtonCommand;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import javafx.fxml.FXML;
import javafx.scene.control.Button; // Ensure you import the JavaFX Button
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class HistoryButtonDispatcher extends AbstractDispatcher {
    private final DropDownButtonCommand dropDownButtonCommand;
    private final LocalizationController localizationController;

    @FXML private Label textField;
    @FXML private Button dropdownButton;

    public HistoryButtonDispatcher(final DropDownButtonCommand dropDownButtonCommand, LocalizationController localizationController) {
        this.dropDownButtonCommand = dropDownButtonCommand;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        textField.setText(localizationController.localize("ui.pipeline.history"));
        dropdownButton.setOnAction(e -> dropDownButtonCommand.execute());
    }
}