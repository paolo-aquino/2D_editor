package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.backend.Controller.EditControllerInterface;
import ch.supsi.project.frontend.command.EditDefaultDirectoryMenuCommand;
import ch.supsi.project.frontend.command.EditUndoCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.net.URL;
import java.util.ResourceBundle;

public class EditMenuDispatcher implements DispatcherHandler {
    private final EditDefaultDirectoryMenuCommand editDefaultDirectoryMenuCommand;
    private final EditUndoCommand editUndoCommand;

    @FXML private MenuItem editUndo;
    @FXML private MenuItem editDefaultDirectory;
    @FXML private Menu editLanguage;

    public EditMenuDispatcher(final ImageEditor imageEditor, final ImageController imageController) {
        this.editUndoCommand = new EditUndoCommand(imageEditor, imageController);
        this.editDefaultDirectoryMenuCommand = new EditDefaultDirectoryMenuCommand();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        editDefaultDirectory.setOnAction(e -> editDefaultDirectoryMenuCommand.execute());
        editUndo.setOnAction(e -> editUndoCommand.execute());

        editUndo.textProperty().set("undo");
        // CTRL + Z on Windows, CMD + Z on macOS
        editUndo.setAccelerator(new KeyCodeCombination(
                KeyCode.Z,
                KeyCombination.SHORTCUT_DOWN
        ));

        editDefaultDirectory.setText("Default Directory");
        editLanguage.setText("Language");
    }
}