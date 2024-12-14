package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;

public interface UndoHandler {
    void undo(ImageFile imageFile);
}
