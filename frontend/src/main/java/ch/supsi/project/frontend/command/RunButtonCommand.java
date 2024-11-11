package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.LogListController;
import ch.supsi.project.frontend.controller.PipelineListController;
import ch.supsi.project.frontend.controller.UIElementController;
import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.ImageOperation;

import java.util.ArrayList;
import java.util.List;

public class RunButtonCommand implements MenuCommand {
    private final ImageEditor imageEditor;
    private final PipelineListController pipelineListController;
    private final ImageController imageController;
    private final UIElementController uiElementController;
    private final LogListController logListController;


    public RunButtonCommand(PipelineListController pipelineListController, ImageController imageController, ImageEditor imageEditor, UIElementController uiElementController, LogListController logListController) {
        this.pipelineListController = pipelineListController;
        this.imageController = imageController;
        this.imageEditor = imageEditor;
        this.uiElementController = uiElementController;
        this.logListController = logListController;
    }

    @Override
    public void execute() {
        if(imageEditor.getStatus() == EditorStatus.IMAGE_LOADED) {
            imageEditor.setStatusInProgress();
            uiElementController.setEnable(EditorStatus.IN_PROGRESS);
        }

        for(ImageOperation operation : pipelineListController.getOperations()) {
            operation.execute(imageController.getImage());
            imageController.notifyObservers();
        }

        logListController.addOperations(
                new ArrayList<>() {{
                    for (ImageOperation operation : pipelineListController.getOperations()) {
                        add(operation.getLogName());
                    }
                }}
        );

        pipelineListController.resetImageOperation();
    }
}