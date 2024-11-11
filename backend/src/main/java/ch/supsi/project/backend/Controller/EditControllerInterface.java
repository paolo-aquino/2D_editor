package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.type.ImageFile;

public interface EditControllerInterface{
    public void flipVertical(ImageFile imageFile);
    public void flipHorizontal(ImageFile imageFile);
    public void rotateRight(ImageFile imageFile);
    public void rotateLeft(ImageFile imageFile);
    public void negative(ImageFile imageFile);
}

