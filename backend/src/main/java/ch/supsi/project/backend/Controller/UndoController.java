package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.memento.ImageCareTaker;
import ch.supsi.project.backend.images.type.ImageFile;

public class UndoController extends Controller implements UndoControllerInterface{
    private static UndoController instance;

    private static CaretakerInterface caretakerInterface;

    private UndoController() {
        caretakerInterface = ImageCareTaker.getInstance();
    }
    public static UndoController getInstance() {
        if (instance == null) {
            instance = new UndoController();
        }
        return instance;
    }
    @Override
    public void undo(ImageFile imageFile){
        caretakerInterface.undo(imageFile);
    }
}
