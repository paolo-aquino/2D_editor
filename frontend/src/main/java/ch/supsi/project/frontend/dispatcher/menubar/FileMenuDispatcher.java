package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.*;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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

    public FileMenuDispatcher(final ImageEditor imageEditor) {
        this.newFileMenuCommand = new NewFileMenuCommand();
        this.openFileMenuCommand = new OpenFileMenuCommand(imageEditor);
        this.saveFileMenuCommand = new SaveFileMenuCommand();
        this.saveFileAsMenuCommand = new SaveFileAsMenuCommand();
        this.quitMenuCommand = new QuitMenuCommand();
    }

    @FXML
    public void newFile(ActionEvent event) {
        newFileMenuCommand.execute();
    }

    @FXML
    public void openFile(ActionEvent event) {
        openFileMenuCommand.execute();
    }

    @FXML
    public void saveFile(ActionEvent event) {
        saveFileMenuCommand.execute();
    }

    @FXML
    public void saveFileAs(ActionEvent event) {
        saveFileAsMenuCommand.execute();
    }

    @FXML
    public void quit(ActionEvent event) {
        quitMenuCommand.execute();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fileNew.setOnAction(this::newFile);
        fileOpen.setOnAction(this::openFile);
        fileSave.setOnAction(this::saveFile);
        fileSaveAs.setOnAction(this::saveFileAs);
        fileQuit.setOnAction(this::quit);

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