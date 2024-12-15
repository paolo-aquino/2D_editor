package ch.supsi.project.frontend.command;


import ch.supsi.project.frontend.controller.AboutMediator;

public class AboutCommand implements Command {

    protected AboutMediator mediator;

    protected AboutCommand(AboutMediator mediator) {
        this.mediator = mediator;
    }

    public static AboutCommand create(AboutMediator mediator) throws InstantiationException {
        if (mediator == null) {
            throw new InstantiationException("command controller cannot be null!");
        }
        return new AboutCommand(mediator);
    }

    @Override
    public void execute() {
        mediator.showAbout();
    }
}