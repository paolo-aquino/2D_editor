package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.*;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.net.URL;
import java.util.ResourceBundle;

public class FileMenuDispatcher implements DispatcherHandler {

    private final NewFileMenuCommand newFileMenuCommand;
    private final OpenFileMenuCommand openFileMenuCommand;
    private final SaveFileMenuCommand saveFileMenuCommand;
    private final SaveFileAsMenuCommand saveFileAsMenuCommand;
    private final QuitMenuCommand quitMenuCommand;

    private @FXML MenuItem fileNew;
    private @FXML MenuItem fileOpen;
    private @FXML MenuItem fileSave;
    private @FXML MenuItem fileSaveAs;
    private @FXML MenuItem fileQuit;

    public FileMenuDispatcher(final ImageEditor imageEditor, final ImageController imageController) {
        this.newFileMenuCommand = new NewFileMenuCommand();
        this.openFileMenuCommand = new OpenFileMenuCommand(imageEditor, imageController);
        this.saveFileMenuCommand = new SaveFileMenuCommand(imageEditor, imageController);
        this.saveFileAsMenuCommand = new SaveFileAsMenuCommand(imageEditor, imageController);
        this.quitMenuCommand = new QuitMenuCommand();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fileNew.setOnAction(e -> newFileMenuCommand.execute());
        fileOpen.setOnAction(e -> openFileMenuCommand.execute());
        fileSave.setOnAction(e-> saveFileMenuCommand.execute());
        fileSaveAs.setOnAction(e -> saveFileAsMenuCommand.execute());
        fileQuit.setOnAction(e -> quitMenuCommand.execute());

        fileNew.textProperty().set("new");
        fileOpen.textProperty().set("open");
        fileSave.textProperty().set("save");
        fileSaveAs.textProperty().set("saveAs");
        fileQuit.textProperty().set("quit");

        // CTRL + N on Windows, CMD + N on macOS
        fileNew.setAccelerator(new KeyCodeCombination(
                KeyCode.N,
                KeyCombination.SHORTCUT_DOWN
        ));

        fileOpen.setAccelerator(new KeyCodeCombination(
                KeyCode.O,
                KeyCombination.SHORTCUT_DOWN
        ));

        // CTRL + S on Windows, CMD + S on macOS
        fileSave.setAccelerator(new KeyCodeCombination(
                KeyCode.S,
                KeyCombination.SHORTCUT_DOWN
        ));

        // CTRL + SHIFT + S on Windows, CMD + SHIFT + S on macOS
        fileSaveAs.setAccelerator(new KeyCodeCombination(
                KeyCode.S,
                KeyCombination.SHORTCUT_DOWN,
                KeyCombination.SHIFT_DOWN
        ));
    }
}