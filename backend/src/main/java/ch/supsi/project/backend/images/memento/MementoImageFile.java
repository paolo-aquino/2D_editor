package ch.supsi.project.backend.images.memento;

import ch.supsi.project.backend.images.type.ImageFile;

public interface MementoImageFile {

    public ImageFile save();
    void restore(ImageFile memento);

    //public MementoImageFile save();
    //void restore(MementoImageFile memento);

}
