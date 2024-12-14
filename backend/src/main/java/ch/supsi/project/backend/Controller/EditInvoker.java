package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.edit.*;
import ch.supsi.project.backend.images.type.ImageFile;

public class EditInvoker implements Controller{
    private static EditInvoker instance;
    private Visitor flipHorizontal;
    private Visitor flipVertical;
    private Visitor negative;
    private Visitor rotateRight;
    private Visitor rotateLeft;

    private EditInvoker() {
        this.flipVertical= VisitorFlipVertical.getInstance();
        this.flipHorizontal= VisitorFlipHorizontal.getInstance();
        this.negative= VisitorNegative.getInstance();
        this.rotateLeft= VisitorRotateLeft.getInstance();
        this.rotateRight= VisitorRotateRight.getInstance();
    }
    public static EditInvoker getInstance() {
        if (instance == null) {
            instance = new EditInvoker();
        }
        return instance;
    }
    public void flipVerticaly(ImageFile imageFile){
        imageFile.accept(flipVertical);
    }
    public void flipHorizontaly(ImageFile imageFile){
        imageFile.accept(flipHorizontal);
    }

    public void rotateRight(ImageFile imageFile){
        imageFile.accept(rotateRight);
    }
    public void rotateLeft(ImageFile imageFile) {
        imageFile.accept(rotateLeft);
    }

    public void negative(ImageFile imageFile){
        imageFile.accept(negative);
    }
}