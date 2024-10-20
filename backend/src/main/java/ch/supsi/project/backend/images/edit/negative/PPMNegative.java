package ch.supsi.project.backend.images.edit.negative;

import ch.supsi.project.backend.images.ImageCommand;
import ch.supsi.project.backend.images.ImageFile;

public class PPMNegative implements ImageCommand, NegativeInterface{
    private static PPMNegative instance;
    private PPMNegative() {
    }
    public static PPMNegative getInstance() {
        if (instance == null) {
            instance = new PPMNegative();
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
