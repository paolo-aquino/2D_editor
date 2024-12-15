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
        if (handler == null) {
            throw new InstantiationException("Handler cannot be null!");
        }
        return new OpenFileMediator(handler);
    }

    public void openFile(Image image, DispatcherComponent dispatcherComponent) {
        if (handler.isInProgress()) {
            AlertDTO alert = new AlertDTO(
                Alert.AlertType.CONFIRMATION,
                localizationController.localize("ui.alert.openfile.title"),
                localizationController.localize("ui.alert.openfile.header"),
                localizationController.localize("ui.alert.openfile.content")
            );
            if (!AlertView.show(alert)) {
                return;
            }
        }

        handler.setInProgress(false);

        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile());

        // Create extension filters for supported file types
        List<String> supportedExtensions = new ArrayList<>();
        for (String fileType : handler.getSupportedExtensions()) {
            try {
                String wildcard = "*" + fileType;
                supportedExtensions.add(wildcard);
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(fileType.toUpperCase() + " files", wildcard));
            } catch (Exception ignored) {
                System.err.println("Error adding file type filter: " + fileType);
            }
        }

        // Add an "All Supported Files" filter
        if (!supportedExtensions.isEmpty()) {
            fileChooser.getExtensionFilters().add(
                0, // Add at the top of the list
                new FileChooser.ExtensionFilter("All Supported Files", supportedExtensions)
            );
        }

        File file = fileChooser.showOpenDialog(parentStage);
        if (file != null) {
            try {
                ImageFile imageFile = handler.loadImage(file.toPath());
                handler.setCurrentImagePath(file.toPath());
                image.setImage(imageFile);
                dispatcherComponent.setEnable(ProcessState.LOADED);
            } catch (IOException e) {
                AlertDTO alert = new AlertDTO(
                    Alert.AlertType.ERROR,
                    localizationController.localize("ui.alert.errorload.title"),
                    localizationController.localize("ui.alert.errorload.header"),
                    e.getMessage()
                );
                AlertView.show(alert);
            }
        }
    }
}

