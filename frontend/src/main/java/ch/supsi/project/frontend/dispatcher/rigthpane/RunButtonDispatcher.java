package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.command.RunButtonCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.LogListController;
import ch.supsi.project.frontend.controller.PipelineListController;
import ch.supsi.project.frontend.controller.UIElementController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.observer.UIElementObserver;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class RunButtonDispatcher implements DispatcherHandler, UIElementObserver {
    final private RunButtonCommand runButtonCommand;
    final private UIElementController uiElementController;

    @FXML private Button runButton;

    public RunButtonDispatcher(final PipelineListController pipelineListController, final ImageController imageController, final ImageEditor imageEditor, final UIElementController uiElementController, LogListController logListController) {
        this.runButtonCommand = new RunButtonCommand(pipelineListController, imageController, imageEditor, uiElementController, logListController);
        this.uiElementController = uiElementController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        uiElementController.registerObserver(EditorStatus.IMAGE_LOADED,this);
        runButton.setDisable(true);
        runButton.setText("Run");
        runButton.setOnAction(e -> runButtonCommand.execute());
    }

    @Override
    public void updateDisable(boolean enable) {
        runButton.setDisable(enable);
    }
}