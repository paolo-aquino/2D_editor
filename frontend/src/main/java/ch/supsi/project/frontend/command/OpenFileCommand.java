package ch.supsi.project.frontend.command;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.component.ConfirmationPopup;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.ImageVisibleController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.controller.UIElementController;
import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.UserPreferences;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.Objects;

public class OpenFileCommand implements Command {
    private final ImageEditor imageEditor;
    private final ImageController imageController;
    private final ImageVisibleController imageVisibleController;
    private final LocalizationController localizationController;
    private final UIElementController uiElementController;
    private final Stage primaryStage;

    public OpenFileCommand(ImageEditor imageEditor, ImageController imageController, LocalizationController localizationController, ImageVisibleController imageVisibleController, UIElementController uiElementController, Stage primaryStage) {
        this.imageEditor = imageEditor;
        this.imageController = imageController;
        this.localizationController = localizationController;
        this.imageVisibleController = imageVisibleController;
        this.uiElementController = uiElementController;
        this.primaryStage = primaryStage;
    }

    @Override
    public void execute() {
        if (Objects.requireNonNull(imageEditor.getStatus()) == EditorStatus.IN_PROGRESS) {
            ConfirmationPopup popup = new ConfirmationPopup(
                    localizationController.localize("ui.alert.openfile.title"),
                    localizationController.localize("ui.alert.openfile.header"),
                    localizationController.localize("ui.alert.openfile.content")
            );

            if (!popup.show())
                return;
        }
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile());
        File file = fileChooser.showOpenDialog(primaryStage);

        if (file != null) {
            if (imageEditor.getStatus() == EditorStatus.NOT_STARTED)
                imageVisibleController.setOnImageLoad();

            ImageFile imageFile = imageEditor.loadImage(file.toPath());
            uiElementController.setEnable(EditorStatus.IMAGE_LOADED);

            imageEditor.setCurrentImagePath(file.toPath());
            imageController.setImage(imageFile);
        }
    }
}