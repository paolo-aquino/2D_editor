package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.component.AlertPopup;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.scene.control.Alert;

public class QuitMediator extends AbstractMediator {
    protected ImageEditor handler;

    protected QuitMediator(ImageEditor handler) {
        super();
        this.handler = handler;
    }

    public static QuitMediator create(ImageEditor handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new QuitMediator(handler);
    }

    public void quit() {
        if (handler.isInProgress()) {
            AlertPopup popup = new AlertPopup(
                    Alert.AlertType.CONFIRMATION,
                    localizationController.localize("ui.alert.quit.title"),
                    localizationController.localize("ui.alert.quit.header"),
                    localizationController.localize("ui.alert.quit.content")
            );

            if (!popup.show())
                return;
        }

        handler.setInProgress(false);
        parentStage.close();
    }
}