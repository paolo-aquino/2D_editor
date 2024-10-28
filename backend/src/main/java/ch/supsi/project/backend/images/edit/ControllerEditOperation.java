package ch.supsi.project.backend.images.edit;


import ch.supsi.project.backend.images.type.ImageFile;

public class ControllerEditOperation {

    private static ControllerEditOperation instance;

    private static VisitorFlip visitorFlip;
    private static VisitorNegative visitorNegative;
    private static VisitorRotate visitorRotate;

    private ControllerEditOperation() {
    }
    public static ControllerEditOperation getInstance() {
        if (instance == null) {
            instance = new ControllerEditOperation();
            visitorFlip = VisitorFlip.getInstance();
            visitorNegative = VisitorNegative.getInstance();
            visitorRotate = VisitorRotate.getInstance();
        }
        return instance;
    }
    public void rotateImage(ImageFile image) {

    }
    public void flipImage(ImageFile image) {

    }
    public void negativeImage(ImageFile image) {

    }
}
