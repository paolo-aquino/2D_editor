package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.EditDefaultDirectoryMenuCommand;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class EditMenuDispatcher implements DispatcherHandler {
    private final EditDefaultDirectoryMenuCommand editDefaultDirectoryMenuCommand;

    @FXML private MenuItem editUndo;
    @FXML private MenuItem editDefaultDirectory;
    @FXML private Menu editLanguage;

    public EditMenuDispatcher() {
        this.editDefaultDirectoryMenuCommand = new EditDefaultDirectoryMenuCommand();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        editDefaultDirectory.setOnAction(this::editDefaultDirectory);

        editUndo.textProperty().set("undo");
        // CTRL + Z on Windows, CMD + Z on macOS
        editUndo.setAccelerator(new KeyCodeCombination(
                KeyCode.Z,
                KeyCombination.SHORTCUT_DOWN
        ));

        editDefaultDirectory.setText("Default Directory");
        editLanguage.setText("Language");
    }

    @FXML
    public void editDefaultDirectory(ActionEvent e) {
        editDefaultDirectoryMenuCommand.execute();
    }
}