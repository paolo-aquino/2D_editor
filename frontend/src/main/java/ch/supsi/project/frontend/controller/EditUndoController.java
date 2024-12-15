package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;

public class EditUndoController extends AbstractController {
    final protected UndoHandler handler;

    protected EditUndoController(UndoHandler handler) {
        this.handler = handler;
    }

    public static EditUndoController create(UndoHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new EditUndoController(handler);
    }

    public void undo(Image image, Log log, DispatcherComponent component) {
        log.removeLastOperation();
        handler.undo(image.getImage());
        image.updateImage();


        if (log.isListEmpty()) {
            System.out.println(log.isListEmpty());
            component.setDisable(ProcessState.MODIFIED);
        }
    }
}