package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.HelpMediator;

public class HelpCommand implements Command {
    protected HelpMediator mediator;

    protected HelpCommand(HelpMediator mediator) {
        this.mediator = mediator;
    }

    public static HelpCommand create(HelpMediator mediator) throws InstantiationException {
        if (mediator == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new HelpCommand(mediator);
    }

    @Override
    public void execute() {
        mediator.showHelp();
    }
}
