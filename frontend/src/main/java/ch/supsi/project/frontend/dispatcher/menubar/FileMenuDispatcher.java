package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.*;
import ch.supsi.project.frontend.composite.Component;
import ch.supsi.project.frontend.composite.ControlComponent;
import ch.supsi.project.frontend.controller.*;
import ch.supsi.project.frontend.model.ProcessState;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.net.URL;
import java.util.*;

public class FileMenuDispatcher extends AbstractMenuDispatcher implements ControlComponent {
    private final NewFileCommand newFileMenuCommand;
    private final OpenFileCommand openFileMenuCommand;
    private final SaveFileCommand saveFileMenuCommand;
    private final SaveFileAsCommand saveFileAsMenuCommand;
    private final QuitCommand quitMenuCommand;

    private final LocalizationController localizationController;
    private final Map<String, MenuItem> menuItems;

    private @FXML MenuItem fileNew;
    private @FXML MenuItem fileOpen;

    @FXML
    @Component(condition = ProcessState.MODIFIED)
    private MenuItem fileSave;

    @FXML
    @Component(condition = ProcessState.LOADED)
    private MenuItem fileSaveAs;

    private @FXML MenuItem fileQuit;


    public FileMenuDispatcher(final NewFileCommand newFileMenuCommand, final OpenFileCommand openFileMenuCommand, final SaveFileCommand saveFileMenuCommand, final SaveFileAsCommand saveFileAsMenuCommand, final QuitCommand quitMenuCommand, final LocalizationController localizationController) {
        super();
        this.newFileMenuCommand = newFileMenuCommand;
        this.openFileMenuCommand = openFileMenuCommand;
        this.saveFileMenuCommand = saveFileMenuCommand;
        this.saveFileAsMenuCommand = saveFileAsMenuCommand;
        this.quitMenuCommand = quitMenuCommand;
        this.localizationController = localizationController;
        menuItems = new HashMap<>();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fileSave.setDisable(true);
        fileSaveAs.setDisable(true);

        menuItems.computeIfAbsent(fileNew.getId(), v -> fileNew);
        menuItems.computeIfAbsent(fileOpen.getId(), v -> fileOpen);
        menuItems.computeIfAbsent(fileSave.getId(), v -> fileSave);
        menuItems.computeIfAbsent(fileSaveAs.getId(), v -> fileSaveAs);
        menuItems.computeIfAbsent(fileQuit.getId(), v -> fileQuit);

        fileNew.setOnAction(e -> newFileMenuCommand.execute());
        fileOpen.setOnAction(e -> openFileMenuCommand.execute());
        fileSave.setOnAction(e-> saveFileMenuCommand.execute());
        fileSaveAs.setOnAction(e -> saveFileAsMenuCommand.execute());
        fileQuit.setOnAction(e -> quitMenuCommand.execute());

        fileNew.setText(localizationController.localize("ui.file.new"));
        fileOpen.setText(localizationController.localize("ui.file.open"));
        fileSave.setText(localizationController.localize("ui.file.save"));
        fileSaveAs.setText(localizationController.localize("ui.file.saveas"));
        fileQuit.setText(localizationController.localize("ui.file.quit"));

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

    @Override
    public void setEnable(ProcessState state) {
        updateComponentState(state, false);
    }

    @Override
    public void setDisable(ProcessState state) {
        updateComponentState(state, true);
    }
}