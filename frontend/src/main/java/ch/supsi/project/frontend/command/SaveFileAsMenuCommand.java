package ch.supsi.project.frontend.command;


import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.preference.UserPreferences;
import javafx.stage.FileChooser;

import java.io.File;

public class SaveFileAsMenuCommand implements MenuCommand {
    private final ImageEditor editor;
    private final ImageController imageController;

    public SaveFileAsMenuCommand(ImageEditor editor, ImageController imageController) {
        this.editor = editor;
        this.imageController = imageController;
    }

    @Override
    public void execute() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserPreferencesDirectoryPath().toFile());
        fileChooser.setInitialFileName("test");
        File file = fileChooser.showSaveDialog(null);

        if(file != null)
            editor.saveImageAs(imageController.getImage(), file.toPath());
    }
}