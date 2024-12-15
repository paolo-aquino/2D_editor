package ch.supsi.project.frontend.controller;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.view.AlertView;
import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OpenFileMediator extends AbstractMediator {
    protected ImageEditor handler;

    protected OpenFileMediator(ImageEditor handler) {
        super();
        this.handler = handler;
    }

    public static OpenFileMediator create(ImageEditor handler) throws InstantiationException {
        if(handler == null)
            throw new InstantiationException("controller handler cannot be null!");

        return new OpenFileMediator(handler);
    }

    public void openFile(Image image, DispatcherComponent dispatcherComponent) {
        if (handler.isInProgress()) {
            AlertDTO alert = new AlertDTO(Alert.AlertType.CONFIRMATION, localizationController.localize("ui.alert.openfile.title"), localizationController.localize("ui.alert.openfile.header"), localizationController.localize("ui.alert.openfile.content"));
            if(!AlertView.show(alert)){
                return;
            }
        }

        handler.setInProgress(false);

        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile());

        List<FileChooser.ExtensionFilter> filters = new ArrayList<>();
        List<String> extension = new ArrayList<>();
        for (String fileType: handler.getSupportedExtensions()){
            try {
                String ext = "*"+fileType;
                extension.add(ext);
                FileChooser.ExtensionFilter filter = new FileChooser.ExtensionFilter(ext,ext);
                filters.add(filter);
            }catch (Exception ignored){}
        }
        FileChooser.ExtensionFilter allImageFilter = new FileChooser.ExtensionFilter("All supported files",extension);
        fileChooser.getExtensionFilters().addAll(allImageFilter);

        fileChooser.getExtensionFilters().addAll(filters);

        File file = fileChooser.showOpenDialog(parentStage);

        if (file != null) {
            ImageFile imageFile = null;
            try {
                imageFile = handler.loadImage(file.toPath());
            } catch (IOException e) {
                AlertDTO alert = new AlertDTO(Alert.AlertType.ERROR, localizationController.localize("ui.alert.errorload.title"), localizationController.localize("ui.alert.errorload.header"),e.getMessage());
                AlertView.show(alert);
            }

            handler.setCurrentImagePath(file.toPath());
            image.setImage(imageFile);
        }

        dispatcherComponent.setEnable(ProcessState.LOADED);
    }
}