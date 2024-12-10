package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.*;
import ch.supsi.project.frontend.controller.*;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.observer.UIElementObserver;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class FileMenuDispatcher implements DispatcherHandler, UIElementObserver {
    private final NewFileCommand newFileMenuCommand;
    private final OpenFileCommand openFileMenuCommand;
    private final SaveFileCommand saveFileMenuCommand;
    private final SaveFileAsCommand saveFileAsMenuCommand;
    private final QuitCommand quitMenuCommand;

    private final UIElementController uiElementController;
    private final LocalizationController localizationController;

    private @FXML MenuItem fileNew;
    private @FXML MenuItem fileOpen;
    private @FXML MenuItem fileSave;
    private @FXML MenuItem fileSaveAs;
    private @FXML MenuItem fileQuit;

    public FileMenuDispatcher(final ImageEditor imageEditor, final ImageController imageController, final LocalizationController localizationController, final ImageVisibleController imageVisibleController, final PipelineListController pipelineListController, UIElementController uiElementController, Stage primaryStage) {
        this.newFileMenuCommand = new NewFileCommand(imageEditor,imageVisibleController, imageController, pipelineListController, localizationController, uiElementController);
        this.openFileMenuCommand = new OpenFileCommand(imageEditor, imageController, localizationController, imageVisibleController, uiElementController, primaryStage);
        this.saveFileMenuCommand = new SaveFileCommand(imageEditor, imageController);
        this.saveFileAsMenuCommand = new SaveFileAsCommand(imageEditor, imageController, primaryStage);
        this.quitMenuCommand = new QuitCommand(localizationController, imageEditor);
        this.uiElementController = uiElementController;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        uiElementController.registerObserver(EditorStatus.IN_PROGRESS,this);
        fileSave.setDisable(true);
        fileSaveAs.setDisable(true);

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
    public void updateDisable(boolean enable) {
        fileSave.setDisable(enable);
        fileSaveAs.setDisable(enable);
    }
}