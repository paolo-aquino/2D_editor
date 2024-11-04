package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ListViewController;
import ch.supsi.project.frontend.model.ImageOperation;

public class AddButtonCommand implements MenuCommand {
    private ImageOperation imageOperation;
    private final ListViewController listViewController;


    public AddButtonCommand(ListViewController listViewController) {
        this.listViewController = listViewController;
    }

    public void setImageOperation(ImageOperation imageOperation) {
            this.imageOperation = imageOperation;
    }

    @Override
    public void execute() {
        listViewController.addImageOperation(imageOperation);
    }
}