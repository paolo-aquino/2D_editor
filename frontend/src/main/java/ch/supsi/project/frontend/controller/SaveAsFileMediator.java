package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.view.AlertView;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.ImageEditorHandler;
import ch.supsi.project.frontend.model.UserPreferences;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class SaveAsFileMediator extends AbstractMediator{
    protected ImageEditorHandler handler;

    protected SaveAsFileMediator(ImageEditorHandler handler) {
        super();
        this.handler = handler;
    }

    public static SaveAsFileMediator create(ImageEditorHandler handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new SaveAsFileMediator(handler);
    }

    public void saveFileAs(Image image) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile());
        fileChooser.setInitialFileName("image");

        Collection<FileChooser.ExtensionFilter> filters = new ArrayList<>();
        for (String fileType: handler.getSupportedExtensions()){
            try {
                String ext = "*"+fileType;
                FileChooser.ExtensionFilter filter = new FileChooser.ExtensionFilter(ext,ext);
                filters.add(filter);
            }catch (Exception ignored){}
        }
        fileChooser.getExtensionFilters().addAll(filters);
        File file = fileChooser.showSaveDialog(parentStage);

        if(file != null) {
            try {
                handler.saveImageAs(image.getImage(), file.toPath());
            } catch (IOException e){
                AlertDTO alert = new AlertDTO(Alert.AlertType.ERROR, localizationController.localize("ui.alert.errorsave.title"), localizationController.localize("ui.alert.errorsave.header"),e.getMessage());
                AlertView.show(alert);
            }
        }
    }
}