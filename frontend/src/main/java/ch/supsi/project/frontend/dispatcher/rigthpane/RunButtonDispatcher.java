package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.command.RunButtonCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.ListViewController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class RunButtonDispatcher implements DispatcherHandler {
    final private RunButtonCommand runButtonCommand;

    public RunButtonDispatcher(final ListViewController listViewController, final ImageController imageController) {
        this.runButtonCommand = new RunButtonCommand(listViewController, imageController);
    }

    @FXML private Button runButton;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        runButton.setText("Run");
        runButton.setOnAction(e -> runButtonCommand.execute());
    }
}