package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.type.ImageFile;

public interface UndoControllerInterface extends Controller{
    public void undo(ImageFile imageFile);
}
