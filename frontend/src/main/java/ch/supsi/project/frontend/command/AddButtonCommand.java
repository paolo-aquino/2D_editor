package ch.supsi.project.frontend.command;

import ch.supsi.project.frontend.controller.PipelineListController;
import ch.supsi.project.frontend.model.ImageOperation;

public class AddButtonCommand implements MenuCommand {
    private ImageOperation imageOperation;
    final protected PipelineListController pipelineListController;

    public AddButtonCommand(PipelineListController pipelineListController) {
        this.pipelineListController = pipelineListController;
    }

    public void setImageOperation(ImageOperation imageOperation) {
            this.imageOperation = imageOperation;
    }

    @Override
    public void execute() {
        pipelineListController.addImageOperation(imageOperation);
    }
}