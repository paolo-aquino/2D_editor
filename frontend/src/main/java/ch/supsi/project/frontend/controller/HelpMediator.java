package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.view.AlertView;
import javafx.scene.control.Alert;

public class HelpMediator extends AbstractMediator {
    public void showHelp(){
        AlertDTO alert = new AlertDTO(Alert.AlertType.NONE, localizationController.localize("ui.help.help"), localizationController.localize("user.message.welcome"), localizationController.localize("ui.help.content"));
        AlertView.show(alert);
    }
}