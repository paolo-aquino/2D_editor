package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.controller.PipelineListController;
import ch.supsi.project.frontend.controller.PipelineViewController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.observer.PipelineListObserver;
import ch.supsi.project.frontend.observer.PipelineVisibilityObserver;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class PipelineListDispatcher implements DispatcherHandler, PipelineListObserver, PipelineVisibilityObserver {
    final private PipelineListController pipelineListController;
    final private PipelineViewController pipelineViewController;
    private ObservableList<ImageOperation> list;

    @FXML private VBox pipeline;
    @FXML private ListView<ImageOperation> listView;

    public PipelineListDispatcher(PipelineListController pipelineListController, PipelineViewController pipelineViewController) {
        this.pipelineListController = pipelineListController;
        this.pipelineViewController = pipelineViewController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        pipeline.setVisible(false);
        pipelineListController.registerObserver(this);
        pipelineViewController.registerObserver(this);

        list = FXCollections.observableArrayList();
        listView.setItems(list);
    }

    @Override
    public void update(ImageOperation imageOperation) {
        if(imageOperation != null)
            list.add(imageOperation);
        else
            list.clear();
    }

    @Override
    public void updateVisibility(boolean visible) {
        pipeline.setVisible(visible);
    }
}