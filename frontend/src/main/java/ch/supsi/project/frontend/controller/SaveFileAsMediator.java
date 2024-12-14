package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.ImageEditorHandler;
import ch.supsi.project.frontend.model.UserPreferences;
import javafx.stage.FileChooser;

import java.io.File;

public class SaveFileAsMediator extends AbstractMediator{
    protected ImageEditorHandler handler;

    protected SaveFileAsMediator(ImageEditorHandler handler) {
        super();
        this.handler = handler;
    }

    public static SaveFileAsMediator create(ImageEditorHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new SaveFileAsMediator(handler);
    }

    public void saveFileAs(Image image) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile());
        fileChooser.setInitialFileName("test");
        File file = fileChooser.showSaveDialog(parentStage);

        if(file != null)
            handler.saveImageAs(image.getImage(), file.toPath());
    }
}