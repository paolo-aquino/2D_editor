package ch.supsi.project.backend.Controller;

import ch.supsi.project.backend.images.type.FileType;

import java.util.List;

public class SupportedExtensionController{
    private static SupportedExtensionController instance;

    private SupportedExtensionController() {

    }
    public static SupportedExtensionController getInstance() {
        if (instance == null) {
            instance = new SupportedExtensionController();
        }
        return instance;
    }

    public List<String> getSupportedExtensions(){
        return FileType.getSupportedExtensions();
    }

}
