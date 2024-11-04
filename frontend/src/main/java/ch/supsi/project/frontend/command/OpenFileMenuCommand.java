package ch.supsi.project.frontend.command;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.ConfirmationPopup;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.preference.UserPreferences;
import javafx.stage.FileChooser;

import java.io.File;

public class OpenFileMenuCommand implements MenuCommand {
    private final ImageEditor imageEditor;
    private final ImageController imageController;

    public OpenFileMenuCommand(ImageEditor imageEditor, ImageController imageController) {
        this.imageEditor = imageEditor;
        this.imageController = imageController;
    }

    @Override
    public void execute() {
        ConfirmationPopup popup = new ConfirmationPopup(
                "Carica un'immagine",
                "Sei sicuro di voler caricare una nuova immagine?",
                "Le modifiche in corso verranno perse"
        );

        boolean confirmed = popup.show();

        if(confirmed) {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setInitialDirectory(UserPreferences.getInstance().getUserPreferencesDirectoryPath().toFile());
            File file = fileChooser.showOpenDialog(null);

            if(file != null){
                ImageFile imageFile = imageEditor.loadImage(file.toPath());
                imageEditor.setCurrentImagePath(file.toPath());
                imageController.setImage(imageFile);
            }
        }
    }
}