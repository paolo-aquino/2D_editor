package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.LogListController;
import ch.supsi.project.frontend.model.ImageEditor;

public class EditUndoCommand implements MenuCommand {

    final protected ImageEditor editor;
    final protected ImageController controller;
    final protected LogListController listController;

    public EditUndoCommand(ImageEditor editor, ImageController controller, LogListController listController) {
        this.editor = editor;
        this.controller = controller;
        this.listController = listController;
    }

    @Override
    public void execute() {
        if (listController.isListEmpty()) {
            editor.setStatusImageLoaded();
            return;
        }

        listController.removeLastOperation();
        editor.undo(controller.getImage());
        controller.notifyObservers();
    }
}
