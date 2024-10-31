package ch.supsi.project.backend.images.memento;

import ch.supsi.project.backend.images.type.ImageFile;

import java.util.Stack;

public interface CaretakerInterface {
    public void reInitialize();
    public void saveState(MementoImageFile image);
    public void undo(ImageFile image);
}
