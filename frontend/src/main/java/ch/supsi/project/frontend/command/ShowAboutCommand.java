package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.component.AboutPopup;
import ch.supsi.project.frontend.controller.HelpMediator;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.HelpHandler;
import ch.supsi.project.frontend.model.PropertiesHandler;
import ch.supsi.project.frontend.model.PropertiesModel;

public class ShowAboutCommand implements Command {
    private final LocalizationController controller;

    public ShowAboutCommand(LocalizationController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        PropertiesHandler processHandle = PropertiesModel.getInstance();

        AboutPopup aboutPopup = new AboutPopup(processHandle, controller.localize("ui.help.about"), controller.localize("user.message.welcome"));
        aboutPopup.show();
    }
}

//public class ShowAboutCommand implements Command {
//    protected HelpMediator receiver;
//
//    public ShowAboutCommand(HelpMediator receiver) {
//        this.receiver = receiver;
//    }
//
//    public static ShowAboutCommand create(HelpMediator receiver) throws InstantiationException {
//        if (receiver == null) {
//            throw new InstantiationException("command receiver cannot be null!");
//        }
//
//        return new ShowAboutCommand(receiver);
//    }
//
//    @Override
//    public void execute() {
//        receiver.controlAbout();
//    }
//}
