package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.ListViewController;
import ch.supsi.project.frontend.model.ImageOperation;

public class RunButtonCommand implements MenuCommand {
    private final ListViewController listViewController;
    private final ImageController imageController;


    public RunButtonCommand(ListViewController listViewController, ImageController imageController) {
        this.listViewController = listViewController;
        this.imageController = imageController;
    }

    @Override
    public void execute() {
        System.out.println("AAAAAAAAAAAAAAAAA");
        for(ImageOperation operation : listViewController.getOperations()) {
            System.out.println(operation);
            operation.execute(imageController.getImage());
            imageController.notifyObservers();
        }
    }
}