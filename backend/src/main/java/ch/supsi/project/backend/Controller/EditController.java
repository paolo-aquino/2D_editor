package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.edit.Visitor;
import ch.supsi.project.backend.images.edit.VisitorFlip;
import ch.supsi.project.backend.images.edit.VisitorNegative;
import ch.supsi.project.backend.images.edit.VisitorRotate;
import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.memento.ImageCareTaker;
import ch.supsi.project.backend.images.type.ImageFile;

public class EditController extends Controller implements EditControllerInterface{
    private static EditController instance;
    private Visitor flip;
    private Visitor negative;
    private Visitor rotate;
    private CaretakerInterface caretakerInterface;

    private EditController() {
        this.flip= VisitorFlip.getInstance();
        this.negative= VisitorNegative.getInstance();
        this.rotate= VisitorRotate.getInstance();
        this.caretakerInterface= ImageCareTaker.getInstance();
    }
    public static EditController getInstance() {
        if (instance == null) {
            instance = new EditController();
        }
        return instance;
    }

    public void flip(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
        imageFile.accept(flip);
    }
    public void negative(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
        imageFile.accept(negative);
    }
    public void rotate(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
        imageFile.accept(rotate);
    }

}
