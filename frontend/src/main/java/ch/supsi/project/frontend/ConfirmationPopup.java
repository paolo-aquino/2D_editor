package ch.supsi.project.frontend;

import javafx.beans.binding.StringBinding;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

public class ConfirmationPopup {

    private final String title;
    private final String header;
    private final String content;

    public ConfirmationPopup(String title, String header, String content) {
        this.title = title;
        this.header = header;
        this.content = content;
    }

    public boolean show() {
        // ask for confirmation
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        // set focus on cancel button
        Button okButton = (Button) alert.getDialogPane().lookupButton(ButtonType.OK);
        Button cancelButton = (Button) alert.getDialogPane().lookupButton(ButtonType.CANCEL);
        okButton.setDefaultButton(false);
        cancelButton.setDefaultButton(true);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();

        return alert.getResult() == ButtonType.OK;
    }
}