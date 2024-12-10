package ch.supsi.project.frontend.command;


import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.UserPreferences;
import javafx.stage.Stage;
import javafx.stage.FileChooser;

import java.io.File;

public class SaveFileAsCommand implements Command {
    private final ImageEditor editor;
    private final ImageController imageController;
    private final Stage primaryStage;

    public SaveFileAsCommand(ImageEditor editor, ImageController imageController, Stage stage) {
        this.editor = editor;
        this.imageController = imageController;
        this.primaryStage = stage;
    }

    @Override
    public void execute() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile());
        fileChooser.setInitialFileName("test");
        File file = fileChooser.showSaveDialog(primaryStage);

        if(file != null)
            editor.saveImageAs(imageController.getImage(), file.toPath());
    }
}