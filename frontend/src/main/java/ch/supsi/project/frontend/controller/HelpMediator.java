package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.command.CloseCommand;
import ch.supsi.project.frontend.component.MyApplicationModalPopup;
import ch.supsi.project.frontend.component.Popup;
import ch.supsi.project.frontend.model.HelpHandler;
import ch.supsi.project.frontend.model.PopupHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

public class HelpMediator extends AbstractMediator implements PopupHandler {

    protected final HelpHandler handler;
    protected LocalizationController localizationController;
    static protected Popup helpPopup;
    static protected Popup aboutPopup;

    protected HelpMediator(HelpHandler handler) {
        super();
        this.handler = handler;
        localizationController = LocalizationController.getInstance();
    }

    public static HelpMediator create(HelpHandler handler) throws InstantiationException {
        if (handler == null) {
            throw new InstantiationException("mediator handler cannot be null!");
        }

        return new HelpMediator(handler);
    }

    public void controlHelp() {
        // show help page...
        if (helpPopup == null) {
            try {
                CloseCommand command;

                command = CloseCommand.create(this);

                Button button = new Button(localizationController.localize("ok"));
                button.setId("helpPopupOkButton");
                button.setOnAction(e -> command.execute());

                helpPopup = MyApplicationModalPopup.create(
                        localizationController.localize("helpPopupTitle"),
                        localizationController.localize("helpPopup"),
                        localizationController.localize("helpMessage"),
                        Alert.AlertType.NONE,
                        ButtonType.CLOSE,
                        null
                );

                command.setPopup(helpPopup);

            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }

        // provide help if reference model says all is ok
        if (handler.help()) {
            this.show(helpPopup);
        }
    }

    public void controlAbout() {
        // show about page here...
        if (aboutPopup == null) {
            try {
                CloseCommand command = CloseCommand.create(this);

                Button button = new Button(localizationController.localize("ok"));
                button.setId("aboutPopupOkButton");
                button.setOnAction(e -> command.execute());

                aboutPopup = MyApplicationModalPopup.create(
                        localizationController.localize("ui.help.about"),
                        localizationController.localize("user.message.welcome"),
                        localizationController.localize("helpMessage"),
                        Alert.AlertType.NONE,
                        ButtonType.CLOSE,
                        null
                );

                command.setPopup(aboutPopup);

            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }

        if (handler.about()) {
            this.show(aboutPopup);
        }
    }

    @Override
    public void show(Popup popup) {
        popup.show();
    }

    @Override
    public void close(Popup popup) {
        popup.close();
    }
}