package ch.supsi.project.frontend.command;


import ch.supsi.project.frontend.ConfirmationPopup;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.application.Platform;

import java.util.Objects;

public class QuitMenuCommand implements MenuCommand {
    final private LocalizationController localizationController;
    private final ImageEditor imageEditor;

    public QuitMenuCommand(LocalizationController localizationController, ImageEditor imageEditor) {
        this.localizationController = localizationController;
        this.imageEditor = imageEditor;
    }

    @Override
    public void execute() {
        if (Objects.requireNonNull(imageEditor.getStatus()) == EditorStatus.IN_PROGRESS) {
            ConfirmationPopup popup = new ConfirmationPopup(
                    localizationController.localize("ui.alert.quit.title"),
                    localizationController.localize("ui.alert.quit.header"),
                    localizationController.localize("ui.alert.quit.content")
            );

            if (!popup.show())
                return;
        }
        Platform.exit();
    }
}