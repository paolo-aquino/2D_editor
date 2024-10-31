package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.type.ImageFile;

public interface EditControllerInterface{
    public void flip(ImageFile imageFile);
    public void negative(ImageFile imageFile);
    public void rotate(ImageFile imageFile);
}
