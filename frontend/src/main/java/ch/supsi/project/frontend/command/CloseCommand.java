package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.component.Popup;
import ch.supsi.project.frontend.model.PopupHandler;

public class CloseCommand implements Command {

    protected PopupHandler receiver;
    private Popup popup;

    protected CloseCommand(PopupHandler receiver) {
        super();
        this.receiver = receiver;
    }

    public static CloseCommand create(PopupHandler receiver) throws InstantiationException {
        if (receiver == null) {
            throw new InstantiationException("command receiver cannot be null!");
        }

        return new CloseCommand(receiver);
    }

    public void setPopup(Popup popup) {
        this.popup = popup;
    }

    @Override
    public void execute() {
        receiver.close(this.popup);
    }
}