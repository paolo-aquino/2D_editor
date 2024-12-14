package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.ImageEditorHandler;
import ch.supsi.project.frontend.model.ProcessState;

public class SaveFileController {
    protected ImageEditorHandler handler;

    protected SaveFileController(ImageEditorHandler handler) {
        this.handler = handler;
    }

    public static SaveFileController create(ImageEditorHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new SaveFileController(handler);
    }

    public void saveFile(Image image, DispatcherComponent component) {
        handler.saveImage(image.getImage());
        component.setDisable(ProcessState.MODIFIED);
    }
}