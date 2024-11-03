package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.model.ImageEditor;

public class NegativeButtonCommand implements MenuCommand{
    final ImageEditor editor;
    final ImageController controller;
    public NegativeButtonCommand(ImageEditor editor, ImageController controller) {
        this.editor = editor;
        this.controller = controller;
    }
    @Override
    public void execute() {
        editor.negative(controller.getImage());
        controller.notifyObservers();
    }
}
