package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.view.AlertView;
import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;
import javafx.scene.control.Alert;

public class NewFileMediator extends AbstractMediator {

    protected ImageEditor handler;

    protected NewFileMediator(ImageEditor handler) {
        super();
        this.handler = handler;
    }

    public static NewFileMediator create(ImageEditor handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new NewFileMediator(handler);
    }

    public void newPage(Image image, Pipeline pipeline, Log log, DispatcherComponent fileMenuDispatcher) {
        if (handler.isInProgress()) {
            AlertDTO alert = new AlertDTO(Alert.AlertType.CONFIRMATION, localizationController.localize("ui.alert.newfile.title"), localizationController.localize("ui.alert.newfile.header"), localizationController.localize("ui.alert.newfile.content"));
            if(!AlertView.show(alert)){
                return;
            }
        }

        image.resetImage();
        pipeline.clear();
        log.resetLog();
        handler.setInProgress(false);
        fileMenuDispatcher.setDisable(ProcessState.NOT_STARTED);
    }
}