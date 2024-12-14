package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.dto.PipelineDTO;
import ch.supsi.project.frontend.model.ObservableHandler;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.observer.PipelineObserver;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class PipelineDispatcher extends AbstractDispatcher implements PipelineObserver {
    final private ObservableHandler<PipelineObserver> observer;
    private ObservableList<ImageOperation> list;

    @FXML private VBox pipeline;
    @FXML private ListView<ImageOperation> listView;

    public PipelineDispatcher(ObservableHandler<PipelineObserver> observer) {
        this.observer = observer;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        observer.registerObserver(this);

        pipeline.setVisible(true);
        list = FXCollections.observableArrayList();
        listView.setItems(list);
    }

    @Override
    public void update(PipelineDTO pipelineDTO) {
        if(pipelineDTO == null) {
            list.clear();
            return;
        }

        if(pipelineDTO.imageOperation() != null)
            list.add(pipelineDTO.imageOperation());
        else
            pipeline.setVisible(pipelineDTO.visible());
    }
}