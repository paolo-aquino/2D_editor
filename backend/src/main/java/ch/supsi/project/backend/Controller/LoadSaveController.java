package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.memento.ImageCareTaker;
import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;
import java.nio.file.Path;

public class LoadSaveController implements LoadSaveControllerInterface {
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
     public ImageFile loadImage(Path filePath) throws IOException {
        caretakerInterface.reInitialize();
        return this.loadSaveInvoker.loadImage(filePath);
    }
    @Override
    public void saveImage(ImageFile image, Path filePath) throws IOException {
        this.loadSaveInvoker.saveImage(image, filePath.toAbsolutePath());
    }
    @Override
    public void saveImageAs(ImageFile imageFile, Path filePath) throws IOException {
        this.loadSaveInvoker.saveImageAs(imageFile, filePath.toAbsolutePath());
    }
}