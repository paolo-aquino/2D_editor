package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.view.AlertView;
import ch.supsi.project.frontend.model.PropertiesHandler;
import javafx.scene.control.Alert;

public class AboutMediator extends AbstractMediator {
    protected PropertiesHandler handler;

    protected AboutMediator(PropertiesHandler handler) {
        this.handler = handler;
    }

    public static AboutMediator create(PropertiesHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new AboutMediator(handler);
    }

    public void showAbout(){
        String content = String.format(
                "Name: %s\nVersion: %s\nBuild Time: %s\nDevelopers: %s",
                handler.getAppName(),
                handler.getAppVersion(),
                handler.getAppBuildTime(),
                handler.getAppDevelopers()
        );

        AlertDTO alert = new AlertDTO(Alert.AlertType.NONE, localizationController.localize("ui.help.about"), localizationController.localize("user.message.welcome"), content);
        AlertView.show(alert);
    }
}