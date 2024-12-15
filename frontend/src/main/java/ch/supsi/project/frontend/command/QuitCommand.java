package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.QuitMediator;

public class QuitCommand implements Command {
    protected final QuitMediator controller;

    protected QuitCommand(QuitMediator controller) {
        this.controller = controller;
    }

    public static QuitCommand create(QuitMediator controller) throws InstantiationException {
        if (controller == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new QuitCommand(controller);
    }

    @Override
    public void execute() {
        controller.quit();
    }
}