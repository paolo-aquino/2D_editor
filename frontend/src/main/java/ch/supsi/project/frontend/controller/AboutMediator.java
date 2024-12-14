package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.component.AlertPopup;
import ch.supsi.project.frontend.model.PropertiesHandler;
import ch.supsi.project.frontend.model.PropertiesModel;
import javafx.scene.control.Alert;

public class AboutMediator extends AbstractMediator{

    public void showAbout(){
        PropertiesHandler properties = PropertiesModel.getInstance();
        String content = String.format(
                "Name: %s\nVersion: %s\nBuild Time: %s\nDevelopers: %s",
                properties.getAppName(),
                properties.getAppVersion(),
                properties.getAppBuildTime(),
                properties.getAppDevelopers()
        );

        AlertPopup popup = new AlertPopup(
                Alert.AlertType.CONFIRMATION,
                localizationController.localize("ui.help.about"),
                localizationController.localize("user.message.welcome"),
                content
        );

        popup.show();
    }
}