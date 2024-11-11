package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.memento.ImageCareTaker;
import ch.supsi.project.backend.images.type.ImageFile;

public class EditController extends Controller implements EditControllerInterface{
    private static EditController instance;
    private EditInvoker editInvoker;
    private CaretakerInterface caretakerInterface;

    private EditController() {
        this.editInvoker= EditInvoker.getInstance();
        this.caretakerInterface= ImageCareTaker.getInstance();
    }
    public static EditController getInstance() {
        if (instance == null) {
            instance = new EditController();
        }
        return instance;
    }
    @Override
    public void flipVertical(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
        this.editInvoker.flipVerticaly(imageFile);
    }
    @Override
    public void flipHorizontal(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
        this.editInvoker.flipHorizontaly(imageFile);
    }
    @Override
    public void rotateRight(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
        this.editInvoker.rotateRight(imageFile);
    }
    @Override
    public void rotateLeft(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
        this.editInvoker.rotateLeft(imageFile);
    }
    @Override
    public void negative(ImageFile imageFile){
        this.caretakerInterface.saveState(imageFile);
      this.editInvoker.negative(imageFile);
    }
}
