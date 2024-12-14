package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.view.AlertView;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.ImageEditorHandler;
import ch.supsi.project.frontend.model.ProcessState;
import javafx.scene.control.Alert;

import java.io.IOException;

public class SaveFileMediator extends AbstractMediator {
    protected ImageEditorHandler handler;

    protected SaveFileMediator(ImageEditorHandler handler) {
        this.handler = handler;
    }

    public static SaveFileMediator create(ImageEditorHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new SaveFileMediator(handler);
    }

    public void saveFile(Image image, DispatcherComponent component) {
        try {
            handler.saveImage(image.getImage());
        } catch (IOException e) {
            AlertDTO alert = new AlertDTO(Alert.AlertType.ERROR, localizationController.localize("ui.alert.errorsave.title"), localizationController.localize("ui.alert.errorsave.header"),e.getMessage());
            AlertView.show(alert);
        }

        component.setDisable(ProcessState.MODIFIED);
    }
}