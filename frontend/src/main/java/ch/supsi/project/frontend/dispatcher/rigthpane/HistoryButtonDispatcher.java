package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button; // Ensure you import the JavaFX Button
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class HistoryButtonDispatcher implements DispatcherHandler {

    @FXML private Label textField; // This should be JavaFX TextField
    @FXML private Button dropdownButton; // This should be JavaFX Button

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        textField.setText("History");
    }
}
