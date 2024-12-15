package ch.supsi.project.frontend.dispatcher.centerpane;

import ch.supsi.project.frontend.dto.LogDTO;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import ch.supsi.project.frontend.model.ObservableHandler;
import ch.supsi.project.frontend.observer.LogObserver;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.util.Callback;

import java.net.URL;
import java.util.ResourceBundle;

public class LogHistoryDispatcher extends AbstractDispatcher implements LogObserver {
    final private ObservableHandler<LogObserver> log;

    private ObservableList<String> list;

    @FXML private VBox logBox;
    @FXML private ListView<String> listView;

    public LogHistoryDispatcher(ObservableHandler<LogObserver> log) {
        this.log = log;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        logBox.setVisible(true);
        listView.setVisible(true);

        log.registerObserver(this);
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
    public void update(LogDTO logDTO) {
        if (logDTO == null) {
            list.clear(); // Clear the list if the logDTO is null
            return;
        }

        if (logDTO.operations() != null && !logDTO.undo()) {
            list.clear();
            for (String operation : logDTO.operations()) {
                list.add(0, operation); // Add operations to the start of the list
            }
        }

        if (logDTO.undo() && !list.isEmpty()) {
            list.remove(0); // Remove the most recent operation if undo is true
        }
    }

}