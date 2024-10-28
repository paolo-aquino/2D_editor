package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.edit.Visitor;

public class FileManagerController extends Controller implements FileManagerControllerInterface{
    private static FileManagerController instance;

    private FileManagerController() {
    }
    public static FileManagerController getInstance() {
        if (instance == null) {
            instance = new FileManagerController();
        }
        return instance;
    }
    public void initialize(){
        isInitialized=true;
    }
}
