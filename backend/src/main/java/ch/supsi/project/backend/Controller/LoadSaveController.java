package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.memento.ImageCareTaker;
import ch.supsi.project.backend.images.type.ImageFile;

import java.nio.file.Path;

public class LoadSaveController extends Controller implements LoadSaveControllerInterface {
    private static LoadSaveController instance;

    private LoadSaveInvoker loadSaveInvoker;
    private CaretakerInterface caretakerInterface;

    private LoadSaveController() {
        this.loadSaveInvoker = LoadSaveInvoker.getInstance();
        this.caretakerInterface = ImageCareTaker.getInstance();
    }

    public static LoadSaveController getInstance() {
        if (instance == null) {
            instance = new LoadSaveController();
        }
        return instance;
    }
    @Override
     public ImageFile loadImage(Path filePath) {
        caretakerInterface.reInitialize();
        return this.loadSaveInvoker.loadImage(filePath);
    }
    @Override
    public void saveImage(ImageFile image, Path filePath) {
        this.loadSaveInvoker.saveImage(image, filePath.toAbsolutePath());
    }
    @Override
    public void saveImageAs(ImageFile imageFile, Path filePath) {
        this.loadSaveInvoker.saveImageAs(imageFile, filePath.toAbsolutePath());
    }
}