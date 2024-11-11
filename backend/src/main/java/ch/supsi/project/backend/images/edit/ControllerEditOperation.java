package ch.supsi.project.backend.images.edit;


import ch.supsi.project.backend.images.type.ImageFile;

public class ControllerEditOperation {

    private static ControllerEditOperation instance;

    private static VisitorFlipVertical visitorFlipVertical;
    private static VisitorNegative visitorNegative;
    private static VisitorRotateLeft visitorRotateLeft;

    private ControllerEditOperation() {
    }
    public static ControllerEditOperation getInstance() {
        if (instance == null) {
            instance = new ControllerEditOperation();
            visitorFlipVertical = VisitorFlipVertical.getInstance();
            visitorNegative = VisitorNegative.getInstance();
            visitorRotateLeft = VisitorRotateLeft.getInstance();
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
