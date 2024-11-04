package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.controller.ListViewController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.observer.HistoryListObserver;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ResourceBundle;

public class HistoryListDispatcher implements DispatcherHandler, HistoryListObserver {
    final private ListViewController listViewController;

    @FXML private ListView<ImageOperation> listView;
    private ObservableList<ImageOperation> list;


    public HistoryListDispatcher(ListViewController listViewController) {
        this.listViewController = listViewController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        listViewController.registerObserver(this);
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
}