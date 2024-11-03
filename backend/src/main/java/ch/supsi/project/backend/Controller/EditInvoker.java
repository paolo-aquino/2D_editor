package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.edit.Visitor;
import ch.supsi.project.backend.images.edit.VisitorFlip;
import ch.supsi.project.backend.images.edit.VisitorNegative;
import ch.supsi.project.backend.images.edit.VisitorRotate;
import ch.supsi.project.backend.images.type.ImageFile;

public class EditInvoker extends Controller{
    private static EditInvoker instance;
    private Visitor flip;
    private Visitor negative;
    private Visitor rotate;

    private EditInvoker() {
        this.flip= VisitorFlip.getInstance();
        this.negative= VisitorNegative.getInstance();
        this.rotate= VisitorRotate.getInstance();
    }
    public static EditInvoker getInstance() {
        if (instance == null) {
            instance = new EditInvoker();
        }
        return instance;
    }

    public void flip(ImageFile imageFile){
        imageFile.accept(flip);
    }
    public void negative(ImageFile imageFile){
        imageFile.accept(negative);
    }
    public void rotate(ImageFile imageFile){
        imageFile.accept(rotate);
    }
}
