package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.ConfirmationPopup;
import ch.supsi.project.frontend.controller.*;
import ch.supsi.project.frontend.model.ImageEditor;

public class NewFileMenuCommand implements MenuCommand {
    private final ImageEditor editor;

    private final ImageVisibleController imageVisibleController;
    private final ImageController imageController;
    private final PipelineListController pipelineListController;
    private final LocalizationController localizationController;
    private final UIElementController uiElementController;


    public NewFileMenuCommand(ImageEditor editor, ImageVisibleController imageVisibleController, ImageController imageController, PipelineListController pipelineListController, LocalizationController localizationController, UIElementController uiElementController) {
        this.editor = editor;
        this.imageVisibleController = imageVisibleController;
        this.imageController = imageController;
        this.pipelineListController = pipelineListController;
        this.localizationController = localizationController;
        this.uiElementController = uiElementController;
    }

    @Override
    public void execute() {
        switch (editor.getStatus()) {
            case IN_PROGRESS:
                ConfirmationPopup popup = new ConfirmationPopup(
                        localizationController.localize("ui.alert.newfile.title"),
                        localizationController.localize("ui.alert.newfile.header"),
                        localizationController.localize("ui.alert.newfile.content")
                );

                if(!popup.show())
                    break;

            case IMAGE_LOADED:
                imageVisibleController.setOnNewPage();
                imageController.resetImage();
                pipelineListController.resetImageOperation();
                editor.setStatusNotStarted();
                uiElementController.setAllDisable();
            default:
        }
    }
}