package ch.supsi.project.frontend.component;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

public class AlertPopup {
    private final Alert.AlertType type;
    private final String title;
    private final String header;
    private final String content;

    public AlertPopup(Alert.AlertType type, String title, String header, String content) {
        this.type = type;
        this.title = title;
        this.header = header;
        this.content = content;
    }

    public boolean show() {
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
        }
        return false;
    }
}