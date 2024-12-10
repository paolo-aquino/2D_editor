package ch.supsi.project.frontend.component;

import ch.supsi.project.frontend.model.PropertiesHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class AboutPopup {
    private final PropertiesHandler propertiesHandler;

    private final String title;
    private final String header;

    public AboutPopup(PropertiesHandler propertiesModel, String title, String header) {
        this.propertiesHandler = propertiesModel;
        this.title = title;
        this.header = header;
    }

    public void show() {
        String aboutInfo = String.format(
                "Name: %s\nVersion: %s\nBuild Time: %s\nDevelopers: %s",
                propertiesHandler.getAppName(),
                propertiesHandler.getAppVersion(),
                propertiesHandler.getAppBuildTime(),
                propertiesHandler.getAppDevelopers()
        );

        Alert alert = new Alert(Alert.AlertType.NONE, aboutInfo,ButtonType.CLOSE);
        alert.setTitle(title);
        alert.setHeaderText(header);
        //alert.setContentText(aboutInfo);
        alert.showAndWait();
        if (alert.getResult() == ButtonType.CANCEL) {
            alert.close();
        }
    }
}