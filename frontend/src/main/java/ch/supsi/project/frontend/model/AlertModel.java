package ch.supsi.project.frontend.model;

import javafx.scene.control.Alert;

public class AlertModel {
    private final Alert.AlertType type;
    private final String title;
    private final String header;
    private final String content;

    public AlertModel(javafx.scene.control.Alert.AlertType type, String title, String header, String content) {
        this.type = type;
        this.title = title;
        this.header = header;
        this.content = content;
    }
}
