package ch.supsi.project.backend.images.edit.negative;

import ch.supsi.project.backend.images.ImageCommand;
import ch.supsi.project.backend.images.ImageFile;

public class PGMNegative implements ImageCommand, NegativeInterface{
    private static PGMNegative instance;
    private PGMNegative() {
    }
    public static PGMNegative getInstance() {
        if (instance == null) {
            instance = new PGMNegative();
        }
        return instance;
    }
    @Override
    public void execute(ImageFile imageFile) {

    }

    @Override
    public void negative(ImageFile image) {

    }
}
