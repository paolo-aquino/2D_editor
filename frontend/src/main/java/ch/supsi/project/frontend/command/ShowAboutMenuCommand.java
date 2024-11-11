package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.AboutPopup;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.PropertiesHandler;
import ch.supsi.project.frontend.model.PropertiesModel;

public class ShowAboutMenuCommand implements MenuCommand{
    private final LocalizationController controller;

    public ShowAboutMenuCommand(LocalizationController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        PropertiesHandler processHandle = PropertiesModel.getInstance();

        AboutPopup aboutPopup = new AboutPopup(processHandle, controller.localize("ui.help.about"), controller.localize("user.message.welcome"));
        aboutPopup.show();
    }
}
