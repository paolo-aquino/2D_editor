package ch.supsi.project.frontend.controller;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.component.AlertPopup;
import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;

import java.io.File;

public class OpenFileMediator extends AbstractMediator {
    protected ImageEditor handler;

    protected OpenFileMediator(ImageEditor handler) {
        super();
        this.handler = handler;
    }

    public static OpenFileMediator create(ImageEditor handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new OpenFileMediator(handler);
    }

    public void openFile(Image image, DispatcherComponent dispatcherComponent) {
        if (handler.isInProgress()) {
            AlertPopup popup = new AlertPopup(
                    Alert.AlertType.CONFIRMATION,
                    localizationController.localize("ui.alert.openfile.title"),
                    localizationController.localize("ui.alert.openfile.header"),
                    localizationController.localize("ui.alert.openfile.content")
            );

            if (!popup.show())
                return;
        }

        handler.setInProgress(false);

        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile());
        File file = fileChooser.showOpenDialog(parentStage);

        if (file != null) {
            ImageFile imageFile = handler.loadImage(file.toPath());
            handler.setCurrentImagePath(file.toPath());
            image.setImage(imageFile);
        }

        dispatcherComponent.setEnable(ProcessState.LOADED);
    }
}