package ch.supsi.project.frontend.view;

import ch.supsi.project.frontend.dto.AlertDTO;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

public class AlertView {
    public static boolean show(AlertDTO alertDTO) {
        Alert.AlertType type = alertDTO.type();
        String title = alertDTO.title();
        String header = alertDTO.header();
        String content = alertDTO.content();

        switch (type) {
            case NONE -> {
                Alert alert = new Alert(Alert.AlertType.NONE, content, ButtonType.CLOSE);
                alert.setTitle(title);
                alert.setHeaderText(header);
                alert.showAndWait();

                if (alert.getResult() == ButtonType.CANCEL) {
                    alert.close();
                    return true;
                }
            }
            case CONFIRMATION -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                Button okButton = (Button) alert.getDialogPane().lookupButton(ButtonType.OK);
                Button cancelButton = (Button) alert.getDialogPane().lookupButton(ButtonType.CANCEL);
                okButton.setDefaultButton(false);
                cancelButton.setDefaultButton(false);
                alert.setTitle(title);
                alert.setHeaderText(header);
                alert.setContentText(content);
                alert.showAndWait();

                return alert.getResult() == ButtonType.OK;
            }
            case ERROR -> {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle(title);
                alert.setHeaderText(header);
                alert.setContentText(content);
                alert.showAndWait();
            }
        }
        return false;
    }
}