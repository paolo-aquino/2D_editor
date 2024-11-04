package ch.supsi.project.frontend.command;


import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.model.ImageEditor;

public class SaveFileMenuCommand implements MenuCommand {
    private final ImageEditor editor;
    private final ImageController imageController;

    public SaveFileMenuCommand(ImageEditor editor, ImageController imageController) {
        this.editor = editor;
        this.imageController = imageController;
    }

    @Override
    public void execute() {
        editor.saveImage(imageController.getImage());
    }
}
