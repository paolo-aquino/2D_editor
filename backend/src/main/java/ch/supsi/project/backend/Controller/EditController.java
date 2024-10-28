package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.edit.Visitor;
import ch.supsi.project.backend.images.edit.VisitorFlip;

public class EditController extends Controller implements EditControllerInterface{
    private static EditController instance;
    private Visitor flip;
    private Visitor negative;
    private Visitor rotate;
    private UndoController undoController;

    private EditController() {
    }
    public static EditController getInstance() {
        if (instance == null) {
            instance = new EditController();
        }
        return instance;
    }
    public void initialize(Visitor flip, Visitor negative, Visitor rotate){
        this.flip=flip;
        this.negative=negative;
        this.rotate=rotate;
        isInitialized=true;
    }

}
