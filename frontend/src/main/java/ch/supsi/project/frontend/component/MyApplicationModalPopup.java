package ch.supsi.project.frontend.component;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

public class MyApplicationModalPopup implements Popup {

    protected Alert alert;

    protected MyApplicationModalPopup(String title, String header, String content, Alert.AlertType type, ButtonType buttonType, ButtonType secondButtonType) {
        alert = new Alert(type);
        Button button = (Button) alert.getDialogPane().lookupButton(buttonType);
        button.setDefaultButton(false);

        if(secondButtonType != null) {
            Button secondButton = (Button) alert.getDialogPane().lookupButton(secondButtonType);
            secondButton.setDefaultButton(false);
        }

        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
    }

    public static MyApplicationModalPopup create(String title, String header, String content, Alert.AlertType type, ButtonType buttonType, ButtonType secondButtonType) throws InstantiationException {
        if(title == null || title.isEmpty())
            throw new InstantiationException("popup title cannot be null or empty!");

        if(header == null || header.isEmpty())
            throw new InstantiationException("popup header cannot be null or empty!");

        if(content == null || content.isEmpty())
            throw new InstantiationException("popup content cannot be null or empty!");

        if(type == null)
            throw new InstantiationException("popup type cannot be null or empty!");

        return new MyApplicationModalPopup(title, header, content, type, buttonType, secondButtonType);
    }

    @Override
    public void show() {
        alert.showAndWait();
    }

    @Override
    public void close() {
        alert.close();
    }

}