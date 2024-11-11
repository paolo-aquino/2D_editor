package ch.supsi.project.frontend.dispatcher.centerpane;

import ch.supsi.project.frontend.controller.LogListController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.observer.LogListObserver;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.util.Callback;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class LogHistoryDispatcher implements DispatcherHandler, LogListObserver {
    final private LogListController logListController;
    private ObservableList<String> list;

    @FXML private VBox logBox;
    @FXML private ListView<String> listView;

    public LogHistoryDispatcher(LogListController logListController) {
        this.logListController = logListController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        logBox.setVisible(true);
        listView.setVisible(true);

        logListController.registerObserver(this);
        list = FXCollections.observableArrayList();
        listView.setItems(list);

        listView.setStyle("-fx-background-color: #3b3b3b;");

        listView.setCellFactory(new Callback<>() {
            @Override
            public ListCell<String> call(ListView<String> listView) {
                return new ListCell<>() {
                    @Override
                    protected void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                            setStyle("-fx-background-color: #3b3b3b;"); // Set the background for empty cells
                        } else {
                            setText(item);
                            setAlignment(Pos.CENTER); // Center the item text
                            setStyle("-fx-background-color: #3b3b3b; -fx-text-fill: white;"); // Set the background for non-empty cells
                        }
                    }
                };
            }
        });
    }

    @Override
    public void update(List<String> operations, boolean undo) {
        if (undo && !list.isEmpty()){
            list.remove(0);
            return;
        }

        if (operations == null) {
            list.clear();
        } else {
            for (String operation : operations) {
                list.add(0, operation);
            }
        }
    }
}