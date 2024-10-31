package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.ShowAboutMenuCommand;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCodeCombination;

import java.net.URL;
import java.util.ResourceBundle;

public class HelpMenuDispatcher implements DispatcherHandler {
    private final ShowAboutMenuCommand showAboutMenuCommand;

    @FXML
    private MenuItem helpAbout;

    public HelpMenuDispatcher() {
        this.showAboutMenuCommand = new ShowAboutMenuCommand();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        helpAbout.setOnAction(this::showAbout);

        helpAbout.setText("About");
        helpAbout.setAccelerator(new KeyCodeCombination(javafx.scene.input.KeyCode.F1));
    }

    @FXML
    public void showAbout(ActionEvent e) {
        showAboutMenuCommand.execute();
    }
}
